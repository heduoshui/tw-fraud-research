# 黃果短劇 / RatHat — code and analysis artifacts

This folder holds the recovered code of the sample `黃果短劇（1）.apk` and the tools used to obtain it.
The full analytical report is in [FULL_ANALYSIS.md](FULL_ANALYSIS.md) (and the summary in [README.md](README.md)). This file is a guide to the code.

**The folder contains text only**: decompiled sources, listings, configs, traffic samples.
There are no executables (`.apk`, `.dex`, `.so`) here — they remain on the analysis host in `<analysis-host>/samples/s2/`.
The code is malicious: reading it is fine; it should not be built or run.

## Execution chain

1. The **dropper** `com.dzyigx.otde.kcl` shows a "video service" splash screen, decrypts the embedded APK and installs it.
2. The **loader** in the payload (`Sa` + `libsa.so`) decrypts three dex files from an asset.
3. The **payload** `com.wfh8.wdpj.xz5w` (code in `com.wave.zero.flow`) obtains Accessibility and registers with the control server.
4. After that the server sends commands over WebSocket: overlays on top of banking apps, PIN capture, screen control.
5. Optional modules: a Go shell agent (`libdxs.so`) and the frpc tunnel (`libmedia_codec.so`).

## What is in which folder

| Folder | What it is | How it was obtained |
|---|---|---|
| `01-dropper/` | Dropper code, container decryptor, container config | jadx + the analyst's script |
| `02-loader/` | The dex loader: Java part and `libsa.so` | jadx + Ghidra |
| `03-payload-java/` | The non-virtualized part of the payload | jadx |
| `04-payload-devirt/` | The virtualized part: 1327 methods in 96 classes | custom nmmp devirtualizer |
| `05-native/` | Native libraries | Ghidra, `strings` |
| `06-config/` | Decrypted configs and the manifest | asset decryption |
| `07-c2-protocol/` | Samples of the exchange with the control server | capture in the sandbox |
| `tools/` | The scripts used to obtain all of the above | written during the analysis |

Class and method names in `z.*` and most method names are obfuscated (R8); their meaning was reconstructed from strings and calls.

## 01-dropper — the dropper

- `unvault.py` — decryption of the container with the embedded APK. Two layers:
  the outer `CRLX` (key = SHA-256 of the manifest key and the string `|crlx-v1`), the inner `SVLT` (XOR with a key and IV).
- `vault-config.json` — the container description and the install statistics address (`install_stat.php`).
- `java-core/r_b.java`, `r_d.java`, `r_f.java` — reading and decrypting the container.
- `java-core/h_*.java`, `n_n.java`, `p_f.java` — installation via a PackageInstaller session and the install report.
- `java-core/c_LaunchFix.java`, `c_i.java`, `b_*.java`, `f_*.java` — launching the payload and the lure screen.
- `java-net.nimbus/` — shell classes (`net.nimbus.note.app`).

The dropper code was reviewed selectively, via strings and config; not verified line by line.

## 02-loader — the dex loader

- `Sa.java` — the `Application` class, loads `libsa.so` and replaces the class loader.
- `libsa.decompiled.c` — anti-debugging via `ptrace` and a watcher thread; XOR decryption of the asset with a 32-byte key.
  Asset format: the number of dex files, then for each a length and a body.

## 03-payload-java — the non-virtualized part

The tree `com.wave/zero/flow/`:

| Package | Purpose |
|---|---|
| `service/` | `PlatformAssistDaemon` — the Accessibility service, the center of everything; `CoreTaskAgent` — a background service |
| `inject/` | Overlays: a WebView with HTML from the server, bridge `returnResult`/`sendLog`/`close` |
| `features/credential/` | Capture of the PIN, pattern and lock password |
| `features/payment/` | Capture of input in payment apps |
| `features/screen/` | Screen streaming |
| `features/dxs/` | Self-pairing with wireless debugging (SPAKE2) and launch of the shell agent |
| `keepalive/`, `receiver/` | Autostart: FCM, alarms, tile, widget, boot |
| `security/` | `NativeAuth` (bridge to `libnauth.so`), `Ed25519Auth`, asset decryption |
| `activity/` | Permission-granting screens |

In these files the bodies of 1327 methods are replaced with `native` — their code is in `04-payload-devirt/`.

Individual classes from `z/`:
- `Xl.java` — the control server client: registration (`/n`), WebSocket, headers `X-K`, `X-T`, `X-V`.
- `uxtbqvaye.java` — reading `server_config.json`.
- `C0538la.java` — handling of the `locateValues.json` layouts.
- `G0.java`, `Da.java`, `C0247d4.java`, `Jb.java`, `wmcjkqug.java` — helpers (network, logs, storage).

## 04-payload-devirt — the devirtualized code

One file per class, a list with the method counts is in `INDEX.txt`. The format is a smali-style listing, not Java:

```
### class->method(signature)  [insns=address units=length gap=… bad=…]
0000: const-string v1, 'rt_kp'
0002: invoke-virtual {v8,v1,v2}, android/content/Context->getSharedPreferences(...)
```

Where to start reading:

| File, method | What it does |
|---|---|
| `…service.PlatformAssistDaemon` → `lohbcsmidr(JSONObject)` | The server command dispatcher, about 150 commands |
| `…service.PlatformAssistDaemon` → `itjtvgcao(JSONObject,I)` | Overlay data upload: `POST /p/f`, WebSocket fallback path |
| `…service.PlatformAssistDaemon` → `hhsj()` | Collection of the device state for the server |
| `…security.Ed25519Auth` | Keys and registration signature; keys in `shared_prefs/rt_kp.xml` |
| `…security.AssetKeyDeriver`, `CryptoAssetReader` | Decryption of configs: AES-CBC and XOR |
| `…features.dxs.DxsSetupFlow` | Enabling wireless debugging, reading the pairing code from the screen |
| `z.mi` → `dusfpszfdb` | Upload of payment data to `/p/g` |
| `z.ii` | Capture and replay of the lock password |
| `z.la` | Automatic clicking through permission dialogs and Play Protect |
| `z.ffxhxfettt` | Unpacking and launching the `libmedia_codec.so` tunnel |
| `z.S9` | Parsing of the UI tree |

Limitations of the listing:
- 1323 of 1327 methods parse exactly. Four have junk after the last `return` — their length is determined incorrectly:
  `PlatformAssistDaemon->qpcq`, `z/S9->eum`, `z/mi->cnuu`, `PackageEventReceiver->onReceive`.
- `cmpl-double`/`cmpg-double` are distinguished by analogy with float; the difference is only in NaN handling.
- `try/catch` blocks are not reconstructed: exception handlers appear in the method body without markup.
- The methods from the table above were read, not all 1327.

## 05-native — native libraries

| File | What it is |
|---|---|
| `libnauth.decompiled.c`, `libnauth.jni.decompiled.c` | Request signing with HMAC-SHA256, the server address, the WebSocket URL template. Constants are hardcoded under XOR |
| `libnmmvm.vmInterpret.decompiled.c` | The nmmp interpreter — the opcode table was reconstructed from it |
| `libnmmp.selected.decompiled.c` | Class initialization, stubs and reference-resolution functions of nmmp |
| `libdxs.strings.txt` | Strings of the Go agent: about 770 local HTTP routes, shell commands, server paths `/s/…` |
| `libmedia_codec.frpc.buildinfo.txt` | Build metadata: this is a stock `frpc`, commit `2d3af8a`, Go 1.20.8 |

The logic of `libdxs.so` is not decompiled — strings only.

## 06-config — configuration

- `server_config.json` — the server address, the lure page, `deviceKeySalt`, FCM parameters, the set of requested permissions, the `enableDxs` flag.
- `app_config.json` — interface and behaviour parameters.
- `locateValues.json` — coordinates of lock-screen keys by manufacturer.
- `child.manifest.xml` — the payload manifest.

## 07-c2-protocol — exchange with the server

- `http.tsv` — the list of all HTTP requests of the session.
- `001`, `003`, `005`, `008`, `012` (`.req`/`.resp`) — registration, retrieval of the configuration and lists, log upload.
- `ws.messages.tsv` — WebSocket messages in both directions. Overlay HTML and icons are cut out, long messages are truncated to 1500 characters.

The device identifier and token in these files belong to the sandbox emulator.

## tools — tools

| File | Purpose |
|---|---|
| `devirt.py` | The nmmp devirtualizer: reads the `libnmmp.so` tables, translates the bytecode into a listing |
| `opmap.json` | The "shuffled opcode → standard Dalvik" table, 218 entries |
| `elfu.py` | Minimal ELF parser with relocation resolution, required by `devirt.py` |
| `nrv2e.py` | UPX unpacker (NRV2E method) for `libmedia_codec.so` with a cut-off header |
| `DecompAll.java`, `DecAt.java`, `JniTab.java` | Ghidra headless scripts: full decompilation, decompilation at addresses, the JNI table |

`devirt.py` and `opmap.json` are tied to this build: the table offsets and the opcode permutation of another build will differ.
Run: `python devirt.py <path to libnmmp.so>` from the folder that contains elfu.py and opmap.json (the paths inside the script are relative).

## Where the RatHat family indicators are in the code

Mapping against the Zimperium report of 16.09.2026.

| Indicator | Where to look |
|---|---|
| frpc under the name `libmedia_codec.so` | `04-payload-devirt/z.ffxhxfettt.smali.txt` (the strings `/libmedia_codec.so`); `05-native/libmedia_codec.frpc.buildinfo.txt` |
| Local Go agent, port 7910 | `05-native/libdxs.strings.txt` (`7910`, `7911`); the resource `embedded_http_svc.xml` remained on the analysis host |
| `server_config.json`, `deviceKeySalt`, `pageStyleConfig` | `06-config/server_config.json`; `03-payload-java/z/uxtbqvaye.java` |
| `locateValues.json` | `06-config/locateValues.json`; `04-payload-devirt/z.la.smali.txt`; `03-payload-java/z/C0538la.java` |
| HMAC-SHA256 signature | `05-native/libnauth.decompiled.c`; `03-payload-java/com.wave/zero/flow/security/NativeAuth.java` |
| minicap downloaded from the server | `05-native/libdxs.strings.txt` (`minicap`, `/s/bn/`) |
| "sensitive apps" and "black apps" lists | `PlatformAssistDaemon.smali.txt` (`set_sensitive_apps`, `set_black_apps`); `07-c2-protocol/ws.messages.tsv` |
| The `aiApiKey` field | `06-config/server_config.json` (empty) |
| `SVLT` container + `CRLX` layer (shared with YuanKong) | `01-dropper/unvault.py`; `01-dropper/java-core/r_b.java` |

The conclusion about the relationship rests on matching names and techniques against the text of the reports.
The sample was not checked against the indicators in the Zimperium repository.

## What is not included here

- The samples themselves and unpacked binaries.
- The full jadx tree: of ~5600 payload files, `com.wave.zero.flow` and eight `z` classes were taken. The rest are libraries (Kotlin, OkHttp, BouncyCastle, Firebase) and small obfuscated classes.
- The overlay HTML templates: they come from the server and remained in `<analysis-host>/samples/s2/c2/` on the analysis host.
