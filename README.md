# BotMaster AI Android app

This is an Android WebView client for the existing Render admin dashboard. The Python Telegram bot remains on Render; this APK does not replace or move the backend.

## Build
Run the GitHub Actions workflow named Build BotMaster AI APK. Download the BotMaster-AI-debug-APK artifact from the successful workflow run.

## Connect
Open the app, keep the prefilled Render URL or enter your own HTTPS /admin URL, and enter the Render ADMIN_PASSWORD.

Before using the admin panel, set a strong ADMIN_PASSWORD environment variable in Render. Never put Telegram bot tokens, Render API keys, or other server secrets in the APK.

This is an initial dashboard client. It displays the existing server admin panel; it does not add new backend features or change existing bot files.
