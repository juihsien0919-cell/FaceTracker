# 人臉追蹤測試 Android 專案

- 使用前置相機預覽畫面。
- 使用 Google ML Kit Face Detection 偵測人臉，並以綠色框標示。
- 首次開啟會要求相機權限。
- 最低 Android 版本：Android 6.0 (API 23)。

## 建置 APK

1. 使用 Android Studio 開啟此資料夾 `FaceTracker`。
2. 等待 Gradle 同步及依賴下載完成。
3. 選擇 Build → Build Bundle(s) / APK(s) → Build APK(s)。
4. APK 通常會輸出到 `app/build/outputs/apk/debug/app-debug.apk`。

此環境沒有 Android SDK/Gradle 建置工具，因此目前提供的是可用 Android Studio 開啟的專案原始碼，並非已編譯、可直接安裝的 APK。
