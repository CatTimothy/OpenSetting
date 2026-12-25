# OpenSetting

一個只做一件事的 Android App：點圖示就開啟 Android 系統原生的「設定」。

- 沒有介面、沒有權限、沒有第三方依賴，只用 Android framework API
- 桌面名稱與系統一致（「設定」／Settings），各語言翻譯取自 AOSP 的 `global_action_settings`
- `minSdk = 1`，`targetSdk = 36`

## 安裝

[<img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="54">](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/CatTimothy/OpenSetting)

或從 [GitHub Releases](https://github.com/CatTimothy/OpenSetting/releases/latest) 下載 APK。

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
