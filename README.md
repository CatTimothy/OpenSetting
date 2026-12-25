# OpenSetting

一個只做一件事的 Android App：點圖示就開啟 Android 系統原生的「設定」。

- 沒有介面、沒有權限、沒有第三方依賴，只用 Android framework API
- 桌面名稱與系統一致（「設定」／Settings），各語言翻譯取自 AOSP 的 `global_action_settings`
- `minSdk = 1`，`targetSdk = 36`

## 安裝

[<img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="54">](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22cc.cattimothy.opensetting%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FCatTimothy%2FOpenSetting%22%2C%22author%22%3A%22CatTimothy%22%2C%22name%22%3A%22OpenSetting%22%2C%22additionalSettings%22%3A%22%7B%5C%22allowedSigningCertHashes%5C%22%3A%5C%2283%3A28%3A4E%3A85%3AE6%3AEB%3AEC%3AF1%3A34%3A01%3A51%3A08%3A1C%3AE0%3A61%3ACD%3AF1%3A0B%3ADB%3ADD%3A6A%3A4F%3ABA%3AB3%3AFB%3A91%3AEC%3A6C%3AC8%3A2E%3A62%3A9C%5C%22%7D%22%7D)

或從 [GitHub Releases](https://github.com/CatTimothy/OpenSetting/releases/latest) 下載 APK。

正式版 APK 的簽章憑證 SHA-256：

```text
83:28:4E:85:E6:EB:EC:F1:34:01:51:08:1C:E0:61:CD:F1:0B:DB:DD:6A:4F:BA:B3:FB:91:EC:6C:C8:2E:62:9C
```

上面的 Obtainium 連結已帶入這個雜湊，簽章不符的 APK 會被擋下。手動下載時可以自行核對：

```sh
apksigner verify --print-certs OpenSetting-*.apk
```

## 建置

需要 JDK 17 以上與 Android SDK 36。

```sh
./gradlew assembleDebug
# app/build/outputs/apk/debug/app-debug.apk
```

沒有設定簽署金鑰時，`assembleRelease` 產生的是未簽署的 APK。

## 發佈

推送 `v*` tag 後，GitHub Actions 會建置並簽署 APK，再建立 GitHub Release。
tag 必須與 `app/build.gradle.kts` 的 `versionName` 相同（例如 `v1.0.0`）。

需要先在 repo 設定這些 Actions secrets：

| Secret | 內容 |
| --- | --- |
| `KEYSTORE_BASE64` | keystore 檔案的 base64（`base64 -w0 release.jks`） |
| `KEYSTORE_PASSWORD` | keystore 密碼 |
| `KEY_ALIAS` | 金鑰別名 |
| `KEY_PASSWORD` | 金鑰密碼 |

請使用 RSA 金鑰，舊版 Android 不支援 EC 簽章。

## 授權

[MIT](LICENSE)。App 名稱的翻譯來自 AOSP，採 Apache License 2.0。
