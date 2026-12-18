# 「黃果短劇」 (RatHat family) - full analysis (translation of the original working report)

Source: sample set s2, sandbox run of 2026-12-12 (UTC).  
All times UTC, 12.12.2026.

## Conclusion

Two-stage Android malware targeting Taiwan (the lure is a "short drama" app).  
The dropper installs the second stage — an Accessibility-based banking RAT with overlays for banks,  
a keylogger, lock-screen PIN capture, screen/camera/microphone streaming, SMS and contact theft,  
mass distribution via SMS/WhatsApp/Facebook, and uninstall protection.  
Both stages were produced by a Chinese-language builder ("母包/子包", "工单", a panel with inject templates).

## Chain

| Stage        | Package                        | Label    | SHA-256                                                            |
| ------------ | ------------------------------ | -------- | ------------------------------------------------------------------ |
| Dropper      | `com.dzyigx.otde.kcl`          | 黃果短劇     | `7500b7d68c70271e76842ebd09e0d208ff60653c13cfeb8ac614d2fdbbb8d624` |
| Vault        | `assets/n3vtzn9j.zip` (not a zip) | —     | `5fab5877a9acd80611023b0e382e91c9afce3c8ea3d6a297ef501f38987755eb` |
| Payload      | `com.wfh8.wdpj.xz5w` v9.4.29   | 黃果短劇 Pro | `8ce40402ba79037e8c3eabec2bdddba07dd6b31bc835c9ef469d8d21468289d5` |
| Payload dex  | `stage/classes1.dex` (11 MB)   | —        | `298c632d9aa34991cdb96dc70dc4718c9c85e5d304ba3153f064d6591582b590` |

The dropper is signed with the AOSP testkey (`a40da80a…1bf5dc`).

## Dropper (`net.nimbus.note.app`, template `com.shell.template`)

- Entry point `StartupModel`; ~80 junk components `internal.C_*` and a bloated permission list are noise.
- Vault: a `CRLX` v1 container over `SVLT` v2, both XOR with a key and IV.  
  The key is stored in the manifest meta-data `vault_payload_key`; the outer layer uses `sha256(key + "|crlx-v1")`.  
  `unvault.py` unpacks it correctly.
- Inside: `vault-config.json`, `payload/ult5v.apk` and a Google Play-style "update" web page  
  (`upgrade-template/index.html`, bridge `ShellWebChannel`).
- Installation via a `PackageInstaller` session with `spoofStore: true` (poses as an install from a store;  
  `setInstallReason`, `setRequireUserAction`).
- `BlockingVpnService` (`10.99.0.1`, mode `global`) — a local VPN that blocks the network during installation;  
  its apparent purpose is to cut off Play Protect's cloud check. Inferred from code and config, not verified live.
- Launch mode `accessibility-web`: after installation it leads the victim through enabling Accessibility and  
  shows the lure `https://1201.hgdjxzy6.com/ljxzy/?ch=dbpdwyb`.
- Installation telemetry: POST `https://api.pixelwarzonex.com/install_stat.php`, events  
  `shell_opened`, `child_install_succeeded/failed/cancelled`, `jobId=Po5W7OoTr`, with a device fingerprint.  
  Retry queue via JobScheduler.

## Payload (`com.wave.zero.flow`)

### Protection

- The shell `Sa` → `libsa.so` decrypts the asset `wagueercfbvw` (key `AK` in `Sa`) and brings up `com.wave.zero.flow.App`.
- NMMP (dex-vmp): 265 methods of the main service are moved into `libnmmp.so`/`libnmmvm.so`. Strings remain in the clear.
- `libhidden_api_bypass.so` (LSPosed), Conscrypt and BouncyCastle are bundled.
- An emulator check exists (`isEmulator`, `emulatorReason`); the sandbox masking passed it (`isEmulator:false`).

### Persistence and self-protection

- The Accessibility service `service.PlatformAssistDaemon` is the core.
- 17 keep-alive strategies, 12 of which activated during the run: Device Admin, ContentProvider, MediaRoute,  
  MediaBrowser, FCM, MediaStore observer, JobScheduler, a chain of exact alarms,  
  NotificationListener, Boot, Tile, Widget. Plus a transparent overlay to raise OOM priority.
- It clicks through the following on its own: battery optimization exemption, 15 runtime permissions, disabling Play Protect,  
  Device Admin, "all files access", WRITE_SETTINGS. Button dictionaries for Xiaomi/Huawei/OPPO/vivo/Samsung/Transsion  
  (`locateValues.json`, 900 KB).
- Uninstall protection: it watches the uninstall, reset and App Info screens and antivirus dialogs and navigates back.
- A list of "sensitive" apps from the C2 (30 entries): when one of them is opened, the bot **suspends Accessibility**  
  for 5 s so that the payment app does not see an active service. The list includes PayPay, GPay, Alipay, WeChat,  
  UnionPay, PayPal, Cash App, Binance, OKX, TokenPocket, MetaMask, vendor security centers, the package installer, Settings.

### Capabilities (from the command dictionary and the bot log)

- **Overlays**: `SHOW_INJECTION` — HTML in a WebView on top of the target app, data is sent out via the JS bridge `window.Android.*`.
- **Keylogger** with password-field tracking (`kl_start/stop/fetch/clear`, log type `KSTR`).
- **Lock PIN/pattern/password**: a fake "輸入螢幕鎖定密碼" window (texts in `app_config.json`  
  in 10+ languages), then `UNLOCK_DEVICE`.
- **Remote control**: screen streaming (MediaProjection + UI tree), gestures, input, black screen  
  (styles "Android update", "fingerprint", "face"), input blocking, brightness.
- **Camera and microphone**: `CAMERA_START/SWITCH`, `MICROPHONE_START_RECORDING`.
- **SMS/contacts**: reading, sending, `SMS_SEND_ALL_CONTACTS`, dual-SIM.
- **Self-propagation**: `WA_BULK_*`, `FB_BULK_*` — mass messaging via WhatsApp and Facebook, driven by Accessibility.
- **Files**: listing, upload/download, search, gallery.
- **Other**: geolocation, app list, app blocking, icon hiding, `UNINSTALL_SELF`,  
  `PAYMENT_STRATEGIES` (capture of amounts/fields in payment apps; an empty list was received during the run).
- **DXS** (`libdxs.so`, Go, 8.6 MB): the bot enables developer mode and wireless debugging by itself,  
  pairs with itself (SPAKE2, `libspake2.so`) and launches a binary with shell privileges —  
  `pm grant`, `settings put`, `screencap`, `input`, `reboot -p`, a local HTTP server.  
  `libmedia_codec.so` is a Go binary with SOCKS5 (the "tpx" tunnel). In this build it is **disabled**:  
  `dxsConfig.enableDxs=false`, and `isDxsDeployed:false` during the run.

## C2

Server `https://apk.wanjundgr.asia` (137.220.157.209), okhttp/4.12.0.

| Path                                 | Purpose                                                                                                                 |
| ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------- |
| `POST /n`                            | registration: `di` (android_id), `pk` (device public key), `nc` + `sg` (nonce and 64-byte signature) → token `tk`       |
| `GET /f/ps`                          | state polling                                                                                                           |
| `GET /p/l`, `/p/lh?pkg=`             | all inject templates / one by package                                                                                   |
| `POST /p/k`                          | batched log upload: `ADPT` (adaptation progress), `VAPS` (opened apps), `KSTR` (clicks/keys), `SEVT`                    |
| `POST /p/m`                          | Accessibility lifecycle diagnostics                                                                                     |
| `/p/g`, `/f/u`                       | upload of credentials and files (per the code; not observed during the run)                                             |
| `wss://…/w?d=<id>&model=…&xv=<hmac>` | command channel, JSON `{"type":"order","cmd":…}`                                                                        |

Headers: `X-K` — device id, `X-T` — token, `X-V` — HMAC from `libnauth.so` (before the token is obtained).  
Fallback: FCM, project `xiongy-2ee6e`, sender `663040677529`, topic `all_devices`; a domain-change broadcast exists.  
The C2 address can be overridden with the file `files/host_override.txt`.

### What arrived from the C2 during the run

- `SET_SENSITIVE_APPS` (30), `SET_PAYMENT_STRATEGIES` (empty), `GET_APP_LIST`, `GET_DEVICE_STATE`.
- 4 overlay templates (`SHOW_INJECTION`):

| Target                           | Template                   | What it collects         |
| -------------------------------- | -------------------------- | ------------------------ |
| `jp.naver.line.android`          | 確認 LINE Pay 密碼             | LINE Pay PIN             |
| `tw.com.megabank.mobilebank.pre` | 兆豐銀行 — 行動銀行登入              | ID, login, password, captcha |
| `com.esunbank`                   | 玉山銀行                       | 3 fields + captcha       |
| `com.bbva.nxt_peru`              | BBVA Perú — Iniciar sesión | password                 |

BBVA Perú alongside the Taiwanese targets indicates that the panel is shared across several campaigns.

## Sandbox state at 17:31

- Both packages are installed, Accessibility is enabled, runtime permissions are granted, the battery whitelist is set.
- Device Admin is **not active** (the list is empty), there is no screen lock — PIN capture did not trigger.
- After `ovr.sh` at 17:15 (writing `host_override.txt` and `kill -9`), the process was restarted via `FcmWakeService`  
  (pid 15081), but **did not connect to the C2 again**: the last exchange was at 17:14:38. It appears the Accessibility service  
  did not rebind after the kill.

## IOC

```
apk.wanjundgr.asia          137.220.157.209   C2 (REST + WSS)
api.pixelwarzonex.com       192.238.254.157   install statistics
1201.hgdjxzy6.com           Cloudflare        lure page (/ljxzy/?ch=dbpdwyb)
l4p848.jiangyuxj.com        103.122.245.140-142   lure resource
time.oulin6.com             43.109.134.16-23      lure resource
FCM project xiongy-2ee6e, sender 663040677529, app 1:663040677529:android:9ad1769c3b21b91dd2ca08
deviceKeySalt 038dc77efac505b1e36685388898b41e
jobId Po5W7OoTr
libdxs.so          eed6d479bad31d1401eb76bb727b1c2ad50d58b0fa0240a6a37e3e03ba9439a3
libmedia_codec.so  cfee76ec4317473dd84bc05c76dc2477687315d5ca664faa55f4c929a1a12370
libnauth.so        e1fbf6b7dde03876e9d46947d7c47815709f095ae6954c49de9bb6cb71a37a2c
libsa.so           682025902ccd990a165299bfb8b4a979ddb53cf192a0abbbeeaa3cb6f1e0133d
```

## What remains open

- NMMP method bodies are not devirtualized: the command semantics were reconstructed from names, strings and the bot log,  
  not from the handler code.
- Overlays did not fire live — there are no target apps in the emulator. Where the form is sent  
  (`/p/g` or the WS message `injection_upload`) is per the code, without confirmation in traffic.
- The `sg` and `X-V` algorithms are not analysed (`libnauth.so`, 10 KB — a small task for Ghidra).
- `libdxs.so` and `libmedia_codec.so` were examined by strings only.
- The lure domains (`jiangyuxj`, `oulin6`) may be ordinary site CDN/analytics rather than operator infrastructure.

---

# Addendum: native part, capability assessment, leads

## Additionally analysed

### `libnauth.so` — request signing (fully analysed, Ghidra)

- 5 JNI functions: `getHmacSignature`, `getTimedHmacSignature`, `getC2Host`, `buildWsUrl`, `getCertPin`.
- `X-V` / `xv` = the first 32 hex characters of `HMAC-SHA256(key, deviceId)`.  
  The key is hardcoded and "hidden" with XOR `0xA7`: `38affd935bc98b6bab91ff27cd7f5874`.  
  **Verified**: for `35040e858371d726` it yields `8de8a320c176773d694800f7a6a7c380` — matches the traffic.
- `getTimedHmacSignature` — the same over `deviceId + timestamp`.
- The C2 host is XOR `0xC3` → `apk.wanjundgr.asia`.
- `getCertPin` returns an **empty string**: pinning is provided for but not configured. This is why the MITM worked.

### `libsa.so` — loader

- Anti-debugging: `ptrace(PTRACE_TRACEME)` and a watchdog thread.
- Finds the class `*.Sa` via the call stack, registers `nativeInit`.
- The asset `wagueercfbvw` is a repeating XOR with the 32-byte key `AK`; format `u32 count`, then `u32 len + dex`.  
  The first bytes: count = 3, len = 11,237,876 — exactly the size of `classes1.dex`.
- The decrypted output is written as `.payload_<n>_<id>.dex`.

### `libdxs.so` — agent with shell privileges (Go, strings only)

- Build metadata is scrubbed (`.go.buildinfo` = `unknown`), function names are obfuscated.
- A local HTTP API with ~770 routes: essentially its own uiautomator  
  (`/findByText*`, `/clickElement`, `/dumpHierarchy`), plus `/execShell`, `/filePush`, `/callPhone`,  
  `/answerPhone`, `/enterCipher`, `/confirmLock`, `/disableAccountProtection`, `/clearDeviceOwner`, `/factoryReset`.
- Shell commands: `appops set … ACCESS_RESTRICTED_SETTINGS allow`, `pm grant`, `settings put`,  
  `am broadcast … MASTER_CLEAR`, `recovery --wipe_data`, `dpm wipe-data`.
- Screen via minicap/minitouch; the minicap binary is downloaded from the C2: `/s/bn/<abi>/lib/android-<sdk>/minicap.so`.
- Its own set of C2 paths: `/s/hb`, `/s/tk`, `/s/sh`, `/s/ct`, `/s/vu`, `/s/av`, `/s/lk`, `/s/pc`, `/s/sm`, `/s/mg`, …
- Fallback DNS `114.114.114.114:53`.


### `libmedia_codec.so`

A UPX-packed Go binary with SOCKS5 inside. Not unpacked.

### NMMP

Stock open-source nmmp (export `vmInterpret`, 547 KB of bytecode in `.rodata`). Not devirtualized.

## Capability assessment

This is a mature commercial product (version 9.4.29), not a one-off. Engineering is above average;  
protection against analysis is below average.

Strengths:

- Modular architecture in Kotlin/coroutines, 9 modules, a command dispatcher, an upload queue with deduplication.
- Separate permission-granting scenarios for Xiaomi, Huawei, OPPO, vivo, Transsion, ZTE, Samsung; dictionaries in dozens of languages.
- 17 survival strategies, lifecycle self-diagnostics with reporting to the C2.
- Self-pairing over wireless debugging (own ADB implementation + SPAKE2) to obtain a shell — a rare and complex technique.
- Accessibility pause when payment apps are opened.
- A builder with a validated config, install statistics and a multi-tenant panel.

Weaknesses:

- Strings are not encrypted; a detailed debug log in Chinese goes straight to the C2.
- All of the "cryptography" is XOR: the vault, the asset, the HMAC key, the host.
- The HMAC key is static: knowing it, a request can be signed on behalf of any `deviceId`.
- Certificate pinning is not enabled; there are no backup domains or DGA in the build (only a change via FCM).
- Protection is open-source nmmp and UPX; testkey signature; anti-debugging is a single `ptrace`.
- The emulator check was bypassed by simple property spoofing.
- The protocol shows signs of haste: every command arrives twice (in upper and lower case).

## Leads

There are no personal identifiers (names, emails, nicknames, build paths) in the code. There are infrastructure and stylistic ones.

Infrastructure (most valuable):

- The C2 certificate is issued for `cloud.wanjunerpt.asia` + `apk.wanjundgr.asia` — the second domain is probably the panel.
- C2: nginx 1.24 (Ubuntu) + Node.js/Express, 137.220.157.209. Certificate dated 25.11.2026.
- Statistics: nginx 1.18 (Ubuntu), 192.238.254.157; the certificate also covers `www.pixelwarzonex.com`.  
  The address is in the 192.238.0.0/16 network.
- The lure is behind Cloudflare, certificate `*.hgdjxzy6.com` dated 17.11.2026, page modified 08.12.2026.  
  The subdomain `1201` and the channel `ch=dbpdwyb` look like numbering of affiliate streams.
- CNZZ counter on the lure: `id=1281517367`; Baidu Tongji and Microsoft Clarity are also there — each with its own owner ID.
- Firebase: project `xiongy-2ee6e`, sender `663040677529` — tied to a Google account.

Build and origin:

- Simplified Chinese everywhere: logs, builder errors, server responses ("设备注册成功"), the vocabulary "母包/子包/工单".
- The "sensitive" apps include Alipay, WeChat, 云闪付, security centers of Chinese vendors; DNS 114.114.114.114.
- The builder is sold or rented: fields `ownerUsername`, `jobId`, `aiApiKey`, one template server for Taiwan and Peru.  
  The authors of the kit and the campaign operator are most likely different people.
- Original names: `com.shell.template`, `com.wave.zero.flow`, internal host `appassets.shelltemplate.internal`,  
  files `PlatformAssistDaemon.kt`, `DxsModule.kt`, `RemoteDeployCtrl.kt`, `WhatsAppModule.kt`.
- `r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65` — the identifier of this specific build.
- The payload was built on 11.10.2026; the overlay templates were edited 27.11–05.12.2026 between 10:12 and 14:13 UTC.
- The HMAC key, `deviceKeySalt` and `jobId Po5W7OoTr` are suitable for clustering other samples.

## Not analysed and why

| What                                                    | Why                                                                                                                           |
| ------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| Bodies of the 265 NMMP methods                          | Requires a devirtualizer for nmmp: parsing the tables in `libnmmp.so` and reassembling the dex. Feasible, but a separate multi-hour task. |
| `libmedia_codec.so`                                     | UPX-packed; no `upx` on the analysis host.                                                                                    |
| `libdxs.so` at code level                               | 8.6 MB of obfuscated Go; analysed by strings, routes and commands extracted, handler logic not.                               |
| Live overlay triggering, PIN capture, Device Admin      | The emulator has no target apps and no screen lock; after `kill -9` the bot did not return to the C2.                         |
| DXS live                                                | Disabled in the config; the emulator is x86, the binary is arm64.                                                             |
| The `sg` algorithm at registration                      | 64 bytes with 32-byte keys — looks like Ed25519 over `nc`; the code is in NMMP. Assumption.                                   |
| Active reconnaissance of the C2 and panel               | Deliberately not done: any request from the analysis host would be visible to the operator.                                   |
| WHOIS of the domains                                    | No `whois` on the analysis host.                                                                                              |

---

# Addendum 2: nmmp devirtualization and the tunnel

This section replaces the rows on NMMP, `libmedia_codec.so` and the `sg` algorithm in the "Not analysed" table above.

## nmmp devirtualized

Files on the analysis host, `<analysis-host>/samples/s2/gh/nmmp/`:

- `devirt.py` — the devirtualizer; `opmap.json` — the opcode table; `devirt.smali.txt` — the result (62 thousand lines).

How it works:

- `libnmmp.so` contains 1327 native stubs in 96 classes (not 265 as stated earlier — 265 is only in the main service).  
  Each calls `vmInterpret` from `libnmmvm.so` with a pointer to bytecode in `.rodata`.
- The bytecode is ordinary Dalvik, but the 8-bit opcodes are shuffled; the string, type, field and method pools are custom.
- The opcode table was reconstructed from 235 branches of the interpreter and cross-checked against the bytecode itself: 218 opcodes.
- Validation: 1323 of 1327 methods parse exactly to length, all jumps land on instruction boundaries,  
  the `return` type matched the signature in all 2640 cases.
- 4 methods have a tail of junk after the last `return` — their length is determined incorrectly, the code itself reads fine.
- Weak points of the table: `cmpl-double`/`cmpg-double` are distinguished by analogy with float (only affects NaN);  
  39 opcodes do not occur in this build and are defined only from the interpreter code.

The result is a smali-style listing with names, not Java. It was not reassembled back into a dex.

## What the code confirmed

- **Command dispatcher** — `PlatformAssistDaemon.lohbcsmidr(JSONObject)`. The command name is lowercased,  
  which is why the server sends each one twice. The full list, which was absent from the earlier dictionary:  
  `change_server_url`, `blacklist_device`, `stealth_mode`, `remote_install`/`install_apk`/`install_binary`,  
  `uninstall_app`, `uninstall_self`, `deactivate_admin`, `replay_touch_cipher`, `replay_pay_coords`,  
  `smart_pattern_unlock`/`smart_numeric_unlock`/`smart_mixed_unlock`, `capture_credential`,  
  `get_password_status` (returns `lockPassword`, `passwordHistory`), `album_read_thumbnails`/`album_get_original`,  
  `send_notification`, `dxs_proxy`, `direct_pair`, `auto_wireless_pairing`, `apply_secure_settings`, `mute`,  
  `set_brightness`, `key_event`, `swipe_path`, `long_press_drag`, `screen_capture_*`, `set_view_cache_rules`.
- **Registration**: `sg` = Ed25519 (BouncyCastle) over `deviceId || nonce`. The key pair is generated on the device  
  and stored in `shared_prefs/rt_kp.xml`. The server accepts any presented key, so this is not a protection against bot forgery.
- **Overlay data**: `POST /p/f` with retries; on failure — the WS message `injection_data`; otherwise it is written to disk until reconnection.
- **`/p/g`** — upload of intercepted payment data (module `PaymentCapture`), not of credentials as previously assumed.
- **Two more asset encryption layers**: `CryptoAssetReader.decryptZM26` (XOR) and  
  `AssetKeyDeriver.decryptZM27` — AES-CBC, key = SHA-256 of four "seeds" and the package name.

## `libmedia_codec.so` = frpc

- An unmodified frp client (`github.com/fatedier/frp/cmd/frpc`), commit `2d3af8a` dated 10.10.2023, Go 1.20.8, `vcs.modified=false`.
- Packed with UPX 5.20 with the trailing header cut off — the standard `upx -d` does not work. Unpacked with a custom NRV2E decoder.
- Unpacked image: `<analysis-host>/samples/s2/gh/unp/mc.unpacked.raw`,  
  SHA-256 `afd97c0e9e383e4191fc41ba8e2e130aa5ffaf6650f3806a9c6a645c5125483d`.
- There is no hardcoded config. This is the "tpx" tunnel: it exposes the DXS agent's local API and SOCKS5 through the phone.

## Remains unanalysed

| What                                           | Why                                                                                      |
| ---------------------------------------------- | ---------------------------------------------------------------------------------------- |
| Handler logic of `libdxs.so`                   | 8.6 MB of obfuscated Go; routes and commands are available from strings.                 |
| Live overlays, PIN capture, Device Admin, DXS  | Requires target apps, a screen lock and an arm64 device; the bot has been out of contact since 17:15. |
| Active reconnaissance of the C2 and panel      | Not done: a request from the analysis host would be visible to the operator.             |
| WHOIS                                          | No `whois` on the analysis host.                                                         |
| Reassembling the devirt listing into a dex for jadx | Not done; the listing is readable as is.                                            |
