# 「黃果短劇」 Android banking RAT — technical analysis

TLP:CLEAR. Indicators, behaviour and analysis only. No binaries, no unpacking or C2 client tooling are published here.

**Summary.** A two-stage Android malware family distributed as a fake short-drama video app ("黃果短劇", "Yellow-fruit short drama"), aimed at users in Taiwan. A dropper installs a second-stage banking trojan that abuses the Accessibility service. The second stage can draw fake login overlays on top of banking apps, log keystrokes, capture the screen-lock PIN or pattern, stream the screen, camera and microphone, read and send SMS, and spread itself through WhatsApp and Facebook. The overlay templates delivered by the command server (C2) in the sandbox targeted **Mega Bank (兆豐銀行)**, **E.SUN Bank (玉山銀行)** and **LINE Pay**, plus one bank in Peru. Both stages come from a Chinese-language builder kit with a multi-tenant panel.

The behaviour (fake Google Play update page, local VPN during install, accessibility-driven permission grabbing) matches the pattern the Criminal Investigation Bureau described publicly on 2026-11-26 for fake short-drama apps used in online-banking theft. I make no claim that this exact sample is one of the cases the Bureau handled.

**Contents of this folder:** [FULL_ANALYSIS.md](FULL_ANALYSIS.md) (complete working report, translated), [CODE_GUIDE.md](CODE_GUIDE.md) (map of the recovered code and tools), and the artefacts: `01-dropper/` to `07-c2-protocol/` (decompiled sources, devirtualised nmmp listing, native-library decompilation, configs, captured C2 traffic) and `tools/` (container decryptor, nmmp devirtualiser, UPX/NRV2E unpacker, Ghidra scripts). Text only: no APK, dex or .so files. The code is malicious: read it, do not build or run it. Chinese and Russian strings inside the config files and sources are the malware's own UI text.

Analysis done 2026-12-12 (UTC) on an isolated server with an instrumented Android emulator, plus static reverse engineering. Every statement below is marked as observed in the sandbox or derived from code.

## Samples

| Stage | Package | Label | SHA-256 |
|---|---|---|---|
| Dropper | `com.dzyigx.otde.kcl` | 黃果短劇 | `7500b7d68c70271e76842ebd09e0d208ff60653c13cfeb8ac614d2fdbbb8d624` |
| Encrypted container (asset, not a real zip) | `assets/n3vtzn9j.zip` | — | `5fab5877a9acd80611023b0e382e91c9afce3c8ea3d6a297ef501f38987755eb` |
| Payload | `com.wfh8.wdpj.xz5w` v9.4.29 | 黃果短劇 Pro | `8ce40402ba79037e8c3eabec2bdddba07dd6b31bc835c9ef469d8d21468289d5` |
| Payload dex | `classes1.dex` (11 MB) | — | `298c632d9aa34991cdb96dc70dc4718c9c85e5d304ba3153f064d6591582b590` |

The dropper is signed with the AOSP test key. Payload built 2026-10-11.

## Stage 1: dropper

- Entry point `StartupModel`; about 80 junk components and an inflated permission list as noise.
- The payload APK is hidden in an encrypted container (two XOR layers, key in a manifest meta-data entry).
- Installs it through a `PackageInstaller` session with `spoofStore` (presents the install as coming from a store).
- Shows an HTML "update" page imitating Google Play and runs a local `BlockingVpnService` (10.99.0.1) during install. Purpose, from code only: to cut cloud-based checks while installing. Not verified live.
- Then walks the victim into enabling Accessibility and shows a lure page, `https://1201.hgdjxzy6.com/ljxzy/?ch=dbpdwyb`.
- Install telemetry is posted to `https://api.pixelwarzonex.com/install_stat.php` (events such as `shell_opened`, `child_install_succeeded`).

## Stage 2: payload

**Protection.** A native loader (`libsa.so`) decrypts three dex files from an asset; 265 methods of the main service (1,327 across 96 classes) are virtualised with the open-source "nmmp" dex VM; `libhidden_api_bypass.so` bundled. Strings are not encrypted. Emulator detection exists and was passed by property spoofing in the sandbox.

**Persistence and self-defence.** The core is an Accessibility service. 17 keep-alive strategies (12 active in the run): Device Admin, content provider, JobScheduler, exact alarms, notification listener, boot, tile, widget and others. It clicks through battery-optimisation exclusion, 15 runtime permissions, Play Protect disabling, Device Admin and all-files access, with button dictionaries for Xiaomi, Huawei, OPPO, vivo, Samsung and Transsion. It detects uninstall, reset and App Info screens and navigates away. When one of 30 "sensitive" apps opens (PayPay, Google Pay, Alipay, WeChat, UnionPay, PayPal, Binance, OKX, MetaMask and others) it suspends Accessibility for 5 seconds so the payment app does not see an active service.

**Capabilities** (command dictionary and bot log; handler bodies were recovered by devirtualising nmmp):

| Area | What it does |
|---|---|
| Overlays | `SHOW_INJECTION`: HTML in a WebView over the target app, data returned through a JS bridge |
| Keylogger | key and click logging with password-field tracking |
| Lock-screen capture | fake "enter screen-lock password" window in 10+ languages, then `UNLOCK_DEVICE` |
| Remote control | screen streaming (MediaProjection plus UI tree), gestures, text input, black-screen cover ("Android update", "fingerprint", "face"), input blocking |
| Camera and microphone | start camera, switch camera, record audio |
| SMS and contacts | read, send, send to all contacts, dual-SIM |
| Self-spreading | bulk messaging through WhatsApp and Facebook via Accessibility |
| Files | list, upload, download, search, gallery |
| Other | location, app list, app blocking, icon hiding, self-uninstall, remote APK install, Device Admin removal, server URL change, payment-field capture |
| DXS (disabled in this build) | Go agent that enables developer mode and wireless debugging, pairs with itself and runs shell commands (`pm grant`, `settings put`, `screencap`, `input`); a local HTTP API with about 770 routes |
| Tunnel | `libmedia_codec.so` is an unmodified frp client (UPX-packed), used to expose the DXS API and a SOCKS5 proxy through the phone |

## Command server (observed in sandbox traffic)

`https://apk.wanjundgr.asia` (137.220.157.209), Node.js/Express behind nginx 1.24. Endpoints include device registration (`POST /n`), template lists (`/p/l`), log upload (`POST /p/k`), overlay data (`/p/f`), payment capture (`/p/g`), and a WebSocket command channel (`/w`). Requests are signed with an HMAC computed in `libnauth.so`; certificate pinning is implemented but the pin is empty. A backup channel is Firebase Cloud Messaging (project `xiongy-2ee6e`, sender `663040677529`, topic `all_devices`), which can also push a new C2 address.

What the C2 sent to the sandbox device: a list of 30 sensitive apps, and four overlay templates:

| Target app | Overlay | Collects |
|---|---|---|
| `jp.naver.line.android` | LINE Pay password | LINE Pay PIN |
| `tw.com.megabank.mobilebank.pre` | 兆豐銀行 mobile banking login | ID, user name, password, captcha |
| `com.esunbank` | 玉山銀行 | three fields plus captcha |
| `com.bbva.nxt_peru` | BBVA Perú login | password |

## Indicators

```
apk.wanjundgr.asia        137.220.157.209       C2 (REST + WSS); TLS cert also names cloud.wanjunerpt.asia
api.pixelwarzonex.com     192.238.254.157       install statistics (cert also names www.pixelwarzonex.com)
1201.hgdjxzy6.com         behind Cloudflare     lure page (/ljxzy/?ch=dbpdwyb); cert *.hgdjxzy6.com
l4p848.jiangyuxj.com      103.122.245.140-142   lure page resource (may be a generic CDN)
time.oulin6.com           43.109.134.16-23      lure page resource (may be a generic CDN)
Firebase project xiongy-2ee6e, sender 663040677529, app id 1:663040677529:android:9ad1769c3b21b91dd2ca08
Builder job id Po5W7OoTr; r8 map id 77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65
libsa.so          682025902ccd990a165299bfb8b4a979ddb53cf192a0abbbeeaa3cb6f1e0133d
libnauth.so       e1fbf6b7dde03876e9d46947d7c47815709f095ae6954c49de9bb6cb71a37a2c
libdxs.so         eed6d479bad31d1401eb76bb727b1c2ad50d58b0fa0240a6a37e3e03ba9439a3
libmedia_codec.so cfee76ec4317473dd84bc05c76dc2477687315d5ca664faa55f4c929a1a12370
 (unpacked frpc)  afd97c0e9e383e4191fc41ba8e2e130aa5ffaf6650f3806a9c6a645c5125483d
```

## Additional technical detail

**Full command set** (the dispatcher lower-cases command names, which is why the server sends each command twice, in upper and lower case): `change_server_url`, `blacklist_device`, `stealth_mode`, `remote_install` / `install_apk` / `install_binary`, `uninstall_app`, `uninstall_self`, `deactivate_admin`, `replay_touch_cipher`, `replay_pay_coords`, `smart_pattern_unlock` / `smart_numeric_unlock` / `smart_mixed_unlock`, `capture_credential`, `get_password_status` (returns the lock password and its history), `album_read_thumbnails` / `album_get_original`, `send_notification`, `dxs_proxy`, `direct_pair`, `auto_wireless_pairing`, `apply_secure_settings`, `mute`, `set_brightness`, `key_event`, `swipe_path`, `long_press_drag`, `screen_capture_*`, `set_view_cache_rules`.

**Registration protocol.** The device creates an Ed25519 key pair (stored in `shared_prefs/rt_kp.xml`) and signs `deviceId || nonce` at `POST /n`. The server accepts any presented key, so this does not authenticate the bot. Request signing (`X-V` header and the `xv` WebSocket parameter) is the first 32 hex characters of an HMAC-SHA256 over the device id with a static key hidden by a single-byte XOR in `libnauth.so`; the C2 host name is stored the same way. Because the key is static, the signature can be produced for any device id (the key itself is deliberately not published here). Overlay data is posted to `/p/f` with retries, falls back to a WebSocket `injection_data` message, and is otherwise kept on disk until reconnection. `/p/g` carries intercepted payment data (the `PaymentCapture` module). The C2 address can be overridden by a local file `files/host_override.txt`.

**Asset encryption layers.** Besides the dropper's container, the payload uses an XOR layer (`CryptoAssetReader.decryptZM26`) and an AES-CBC layer (`AssetKeyDeriver.decryptZM27`, key derived from SHA-256 of four seeds and the package name). The `libsa.so` loader decrypts the dex asset with a repeating 32-byte XOR key (format: `u32 count`, then `u32 length + dex` per entry; count 3, first length 11,237,876 = size of `classes1.dex`) and writes `.payload_<n>_<id>.dex`. Anti-debug is a single `ptrace(PTRACE_TRACEME)` plus a watchdog thread.

**nmmp devirtualisation.** `libnmmp.so` holds 1,327 native stubs in 96 classes, each calling `vmInterpret` in `libnmmvm.so` with a pointer to bytecode in `.rodata`. The bytecode is ordinary Dalvik with a shuffled 8-bit opcode table. The table (218 opcodes) was recovered from the 235 branches of the interpreter and checked against the bytecode: 1,323 of 1,327 methods decode with exact length, all branch targets land on instruction boundaries, and the return type matched the signature in all 2,640 cases. Four methods carry trailing junk after the last return. The result is a smali-style listing; it was not rebuilt into a dex.

**DXS agent and tunnel.** `libdxs.so` is a stripped, obfuscated Go binary (8.6 MB, build info scrubbed) exposing a local HTTP API of about 770 routes (an own UI-automation layer: `/findByText*`, `/clickElement`, `/dumpHierarchy`; plus `/execShell`, `/filePush`, `/callPhone`, `/answerPhone`, `/enterCipher`, `/confirmLock`, `/disableAccountProtection`, `/clearDeviceOwner`, `/factoryReset`). Shell commands seen in strings include `appops set ... ACCESS_RESTRICTED_SETTINGS allow`, `pm grant`, `settings put`, `am broadcast ... MASTER_CLEAR`, `recovery --wipe_data` and `dpm wipe-data`. Screen capture uses minicap/minitouch downloaded from the C2 (`/s/bn/<abi>/lib/android-<sdk>/minicap.so`). Wireless-debugging self-pairing uses SPAKE2 (`libspake2.so`). `libmedia_codec.so` is an unmodified frp client (`fatedier/frp`, commit `2d3af8a` of 2023-10-10, Go 1.20.8), UPX-packed with a stripped trailer so `upx -d` fails; it was unpacked with an own NRV2E decoder. It carries no embedded configuration.

**Infrastructure fingerprints.**
- C2 certificate (issued 2026-11-25) names `apk.wanjundgr.asia` and `cloud.wanjunerpt.asia`; the second name is probably the operator panel.
- Statistics server: nginx 1.18 on Ubuntu, 192.238.254.157, in the 192.238.0.0/16 range.
- Lure page: `*.hgdjxzy6.com` certificate issued 2026-11-17, page changed 2026-12-08; sub-domain `1201` and channel `ch=dbpdwyb` look like partner-traffic numbering. The page carries a CNZZ counter (`id=1281517367`) plus Baidu Tongji and Microsoft Clarity, each with its own owner id.
- Overlay templates were edited between 2026-11-27 and 2026-12-05 (10:12 to 14:13 UTC), the payload was built 2026-10-11.
- Clustering values: builder job id `Po5W7OoTr`, `deviceKeySalt` `038dc77efac505b1e36685388898b41e`, r8 map id above, internal names `com.shell.template`, `com.wave.zero.flow`, host `appassets.shelltemplate.internal`, source files `PlatformAssistDaemon.kt`, `DxsModule.kt`, `RemoteDeployCtrl.kt`, `WhatsAppModule.kt`. The dropper is signed with the AOSP test key (`a40da80a…1bf5dc`).

**Weaknesses of the kit** (useful for detection): strings are unencrypted and a detailed Chinese debug log is sent to the C2; all "cryptography" is XOR; certificate pinning is wired up but the pin is empty; no fallback domains or DGA in this build (only the FCM domain switch); the emulator check is defeated by property spoofing; and the whole protocol shows signs of haste.

## Sandbox state at the end of the run

Both packages installed, Accessibility enabled, runtime permissions granted, battery whitelist set. Device Admin was **not** active and there was no screen lock, so PIN capture never triggered. After the test harness overrode the C2 address and killed the process at 17:15 UTC, the bot restarted through its FCM wake service but never reconnected (last exchange 17:14:38).

## Origin and level

Simplified Chinese throughout (logs, server replies, builder vocabulary such as "母包/子包/工单"), sensitive-app list and DNS fallback (114.114.114.114) aimed at the Chinese ecosystem. The builder looks rented or sold (owner and job fields, one template server serving both Taiwan and Peru campaigns), so the kit authors and the campaign operator are probably different people. Mature commercial product (v9.4.29), solid engineering, weak protection (XOR, open nmmp, test-key signature, one ptrace anti-debug check). No personal identifiers were found in the code.

## Not established

- Overlays and PIN capture did not run live: the emulator has no target apps and no screen lock. Where overlay data goes is from code, not from traffic.
- Number of victims and operators are unknown.
- Device Admin and the DXS agent were not active in the run; the DXS agent was analysed from strings and routes only.
- No active probing of the C2 or the panel was done.

Contact: independent researcher, mark@nullward.tech. The sample is available to authorised agencies on request through a secure channel.
