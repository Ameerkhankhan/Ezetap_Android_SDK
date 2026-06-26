# Ezetap Android SDK Integration

An Android application demonstrating end-to-end integration with the **Ezetap (Razorpay POS) Android SDK** for accepting in-person payments on Android-based POS / smart terminals.

The app wraps the `EzeAPI` interface to provide a clean, single-screen POS experience covering device initialization, multiple payment modes, and on-device receipt printing.

## Features

- **SDK Initialization** — Initializes the Ezetap terminal with merchant credentials, currency, and app mode (DEMO / PROD).
- **UPI Payments** — Collects payments via UPI, including payer VPA, customer details, and transaction references.
- **QR Code Payments** — Generates a dynamic QR for scan-and-pay transactions.
- **Card Payments** — Processes card `SALE` transactions with tip handling and customer/reference metadata.
- **Receipt Printing** — Renders a receipt layout to a bitmap and prints it on the integrated POS printer via `EzeAPI.printBitmap`.
- **Unified Response Handling** — Parses and surfaces transaction results, txn IDs, approval references, and error codes from the SDK's `onActivityResult` callbacks.

## Tech Stack

- **Language:** Java & Kotlin
- **Min SDK:** 21 &nbsp;|&nbsp; **Target / Compile SDK:** 35
- **Build System:** Gradle (Kotlin DSL) with version catalogs
- **Payments SDK:** Ezetap Android SDK (`ezetapandroidsdk_3.9.aar`)
- **Supporting Libraries:** AndroidX Core/AppCompat, Material Components, Google Play Services (Base + Location)

## Project Structure

```
app/
├── libs/                         # Bundled Ezetap SDK (.aar)
└── src/main/
    ├── java/com/example/ezetap/
    │   ├── PaymentForEzetapJava.java   # Main POS activity (init, UPI, QR, card, print)
    │   └── PaymentForEzetap.kt         # Kotlin payment activity
    ├── res/layout/                     # POS, payment & receipt layouts
    └── AndroidManifest.xml
```

## Getting Started

### Prerequisites
- Android Studio (Giraffe or newer)
- An Ezetap-supported POS device or test terminal
- Valid Ezetap merchant credentials (app key, merchant name, username)

### Setup
1. Clone the repository:
   ```bash
   git clone https://github.com/Ameerkhankhan/Ezetap_Android_SDK.git
   ```
2. Open the project in Android Studio and let Gradle sync.
3. Update the merchant credentials in `PaymentForEzetapJava#initialize()`:
   ```java
   jsonRequest.put("demoAppKey", "<YOUR_DEMO_APP_KEY>");
   jsonRequest.put("prodAppKey", "<YOUR_PROD_APP_KEY>");
   jsonRequest.put("merchantName", "<YOUR_MERCHANT_NAME>");
   jsonRequest.put("userName", "<YOUR_USERNAME>");
   jsonRequest.put("appMode", "DEMO"); // or "PROD"
   ```
4. Build and run on a connected POS device.

## Permissions

The app requests the permissions required by the Ezetap SDK for device communication:
`INTERNET`, `BLUETOOTH`, `BLUETOOTH_ADMIN`, `BLUETOOTH_CONNECT`, `BLUETOOTH_SCAN`, `ACCESS_FINE_LOCATION`, `READ_PHONE_STATE`.

## Notes

- The credentials bundled in the source are **demo/test values** and should be replaced with your own before production use.
- `local.properties` is intentionally excluded from version control.

## License

This project is provided for demonstration and educational purposes.
