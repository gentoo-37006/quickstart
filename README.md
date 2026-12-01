## FTC-37006 | Gentoo

template codebase / quickstart repo

#### Deploying with YB

Open or sync the project in Android Studio. The myrelib YB plugin generates
**Sloth Push** and **Full Push** automatically. The launcher uses Python 3.

On a new computer, configure the hub Wi-Fi once with
`java -jar .gradle/myrelib/yb.jar config --ssid <SSID> --password <PASSWORD>`.
To pair this computer for Sloth HTTP hot loads, run
`java -jar .gradle/myrelib/yb.jar push full --adb` once.
