## FTC-37006 | Gentoo

template codebase / quickstart repo

#### Deploying with YB

Open or sync the project in Android Studio. The myrelib YB plugin generates
**Sloth Push** and **Full Push** automatically. The launcher uses Python 3.

Run this from the repository root with the Control Hub's
Wi-Fi name and password.

```bash
./gradlew ybConfig --ssid='37006-RC' --password='gentoorobotics'
```

YB uses the saved credentials for Wi-Fi pushes. Run `./gradlew ybConfig`
without options to display the saved settings, including the password.

To pair this computer for Sloth HTTP hot loads, run
`./gradlew ybPush --type full --adb` once.
