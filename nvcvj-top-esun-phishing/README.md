# Phishing site impersonating E.SUN Bank (玉山銀行): nvcvj.top

|   |   |
|---|---|
| **Prepared by** | Independent security researcher (mark@nullward.tech) |
| **Observed** | 2026-12-17, 07:01–07:02 UTC |
| **Report date** | 2026-12-17 |
| **Classification** | TLP:CLEAR for takedown and defensive use |
| **Target brand** | E.SUN Commercial Bank (玉山銀行), official domains `esunbank.com.tw` / `esunbank.com` |
| **Impersonating domain** | `nvcvj.top` (and `www.nvcvj.top`) |
| **Hosting** | Evoxt, AS149440, Japan, `23.27.201.112` |
| **Registrar** | NameSilo, LLC |

## 1. Summary

`nvcvj.top` serves a page that copies the look and branding of E.SUN Bank. The page is titled
**「玉山銀行 E.SUN BANK - 旗艦計畫合約自助取消」** ("E.SUN BANK - Flagship Plan contract self-service cancellation")
and asks the visitor to "verify identity" by entering a **mobile phone number**, then press **「立即取消」** ("Cancel now").
The number is sent to the site's own backend (`/api.php?action=verify_customer`). The page is not operated by E.SUN Bank.

The page is in Traditional Chinese (`zh-TW`) and aimed at E.SUN customers in Taiwan. It reproduces E.SUN's real
customer-service numbers (0800-30-1313 and (02) 2182-1313), the bank's logo layout and its credit-card disclaimer text,
and references a stylesheet on the bank's real card site (`card.esunbank.com.tw`, inside a legacy-Internet-Explorer conditional block).

The domain was registered on 2026-07-01 and is hosted on an address that reverse-IP sources associate with
64 other domains.

We request that the site be taken down, the domain suspended, and that E.SUN Bank and Taiwanese authorities be informed.

## 2. What was observed

All of the following was observed on 2026-12-17 between 07:01 and 07:02 UTC with an automated browser.

1. **Landing page** (HTTP 200, 14,451 bytes, language `zh-TW`). Shows the E.SUN logo and the form "身分認證" (identity
   verification) with one field, 「行動電話」 (mobile phone). Figure 1.
2. **Form behaviour.** The page's script posts the entered value as JSON to
   `https://nvcvj.top/api.php?action=verify_customer` (body `{"input":"<phone number>"}`).
   The script also references a second-step endpoint, `page2.php`, which was not reached in this test.
3. **Test submission.** A clearly fake test number (`0900000000`) was entered. The server answered and the page then displayed
   **「網路錯誤，請重試」** ("Network error, please try again"). No further page was shown, so the later stages of the
   scheme were **not observed**. A session cookie (`PHPSESSID`) was set. Figure 2.
4. **No real personal data** was entered at any point.

![Figure 1. Landing page of nvcvj.top, 2026-12-17 07:01:30 UTC](evidence/4c71eaf680236d66.png){width=90%}

![Figure 2. After submitting a fake test number, 2026-12-17 07:01:39 UTC. The page shows a network error message.](evidence/flow-ccb606e197833d29-1.png){width=90%}

## 3. Why this is impersonation

| Evidence | Detail |
|---|---|
| Brand in title, description and keywords | 「玉山銀行 E.SUN BANK - 旗艦計畫合約自助取消」; keywords include 玉山銀行, 玉山信用卡, 申請信用卡 |
| Real bank phone numbers shown | 0800-30-1313 and (02) 2182-1313, which are E.SUN's published customer-service lines |
| Real bank text copied | Credit-card disclaimer (revolving interest 5.88%–15%, cash-advance fee wording) |
| Real bank assets referenced | Stylesheet `https://card.esunbank.com.tw/EsunCreditweb/css20/layout.css` (inside an IE-conditional comment) and a link to `www.esunbank.com` |
| Domain does not belong to the bank | E.SUN's domains are `esunbank.com.tw` and `esunbank.com`. `nvcvj.top` is a separate registration, privacy-protected |
| Pretext | A "contract self-cancellation" form is a common lure: it prompts people to act quickly to stop a charge or contract they never made |

Automated analysis also matched the page's JavaScript against known phishing-kit components. Matched markers:
`backfix.min.js`, `verify_customer`, `selectivizr`, `prettyCheckable`, `fancyform`, `jquery.autotab`, `popUpDialog`
(signature `88d0a51cc89ac9bd`). These libraries are generic; the match is supporting evidence, not proof of kit identity.

## 4. Infrastructure

| Item | Value |
|---|---|
| Domain | `nvcvj.top`, `www.nvcvj.top` |
| Registered | 2026-07-01 19:13:33 UTC (RDAP); expires 2027-07-01 |
| Registrar | NameSilo, LLC (abuse contact: abuse@namesilo.com) |
| Registrant | Hidden by privacy service (PrivacyGuardian) |
| Domain status | `client transfer prohibited` |
| Name servers | `ns1.dnsowl.com`, `ns2.dnsowl.com`, `ns3.dnsowl.com` |
| IP address | `23.27.201.112` (A record for both `nvcvj.top` and `www.nvcvj.top`) |
| Reverse DNS | `23-27-201-112.ip.evoxt.io` |
| Network | `23.27.201.0/24`, Evoxt (UK), AS149440, hosted in Japan |
| Hosting abuse contact | abuse@evoxt.com |
| CDN / WAF | none detected (origin is directly exposed) |
| TLS certificates | 2 in Certificate Transparency, issuer Let's Encrypt |
| Open service seen by port scan | 22/tcp (OpenSSH 10.0p2, Debian) |

Direct HTTP and TLS requests from the scanning host timed out, and a port scan from the same host found only 22/tcp open,
while the same pages loaded normally when requested through a different network path. This suggests the site restricts who can
reach it. Anyone checking the site should therefore expect timeouts from some networks, and should not take that as evidence
that the site is down.

### Co-hosted domains (not examined)

Reverse-IP lookups (HackerTarget, FOFA) list 64 other domains on `23.27.201.112`. The first 30 are listed below. They were
**not visited or analysed**; many share a short random-name pattern, which is mentioned only as an observation.

`arqgdl.com`, `ayphe.top`, `bviov.top`, `cabdi.top`, `fqdkb.com`, `ghgaa.com`, `gkycg.top`, `gxrwxs.com`, `gyzxj.top`,
`hmymd.top`, `hrrty.top`, `igdqu.com`, `jp01.www123.icu`, `jrmux.top`, `legalknowledg.com`, `lfzjaj.com`, `lusue.com`,
`mkncb.top`, `mzfzt.top`, `onuuw.com`, `orrus.top`, `oxbja.top`, `qignz.com`, `qoawr.com`, `qxoeeg.com`, `rmxyc.top`,
`sdouqx.com`, `spdhm.top`, `udgjb.top`, `urdkwp.com`

## 5. Indicators of compromise

| Type | Value |
|---|---|
| Domain | `nvcvj.top` |
| Domain | `www.nvcvj.top` |
| IPv4 | `23.27.201.112` |
| URL | `https://nvcvj.top/` |
| URL (data collection) | `https://nvcvj.top/api.php?action=verify_customer` |
| URL (next step, referenced in script) | `https://nvcvj.top/page2.php` |
| Page title | `玉山銀行 E.SUN BANK - 旗艦計畫合約自助取消` |
| Name servers | `ns1.dnsowl.com`, `ns2.dnsowl.com`, `ns3.dnsowl.com` |
| HTML snapshot SHA-256 (raw) | `da17f3597115ea1fad2375248de306980d5c45cfe662960351d037ccc7ab535a` |
| HTML snapshot SHA-256 (DOM after JavaScript) | `9707d5988ee404f322d4ceb93b41ddfff0d76a8b3b61bac59c6d700f24082d68` |
| Screenshot 1 SHA-256 | `3dde7ba3f99f0223400997a0b4fb629aa29cc047d95f86074d62a843201a2bb0` |
| Screenshot 2 SHA-256 | `a79976269e6f289b25345f9af40098259a0283ffae7b5e054b7f1efbd3b91132` |

At the time of the check (2026-12-17 07:02 UTC) the domain was **not listed** in OpenPhish, Phishing Army, PhishStats or URLhaus.

## 6. Requests

1. **E.SUN Bank**: confirm that the page is not yours, add the domain to your fraud and blocklist processes, and take
   whatever action you consider appropriate for customers who may have entered data.
2. **Evoxt**: suspend the service at `23.27.201.112` that serves `nvcvj.top`, and preserve logs. Please also review the
   other domains served from the same address.
3. **NameSilo**: suspend `nvcvj.top` (clientHold).
4. **TWCERT/CC and Taiwanese authorities**: for awareness, blocklisting and coordination.

## 7. Limitations

- Only the first step of the form was observed. What the later steps request (for example one-time passwords or ID data) is unknown.
- One visit on 2026-12-17; the site may change or disappear.
- The number of victims and any collected data are unknown. The researcher holds no victim data.
- Co-hosted domains were not analysed.

## 8. Evidence and contact

The two screenshots and HTML snapshots from this report are available on request. SHA-256 values are given in section 5.

Independent security researcher, mark@nullward.tech
mark@nullward.tech
