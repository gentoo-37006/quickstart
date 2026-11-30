## FTC-37006 | Gentoo

template codebase / quickstart repo

### Telemetry

Use `Logger.add` and the diagnostic helpers in actions, components, and opmodes.
The logger preserves repeated text lines within a tick and publishes the most
recent completed batch at up to 10 Hz. In both TeleOp and Auton, the logger
component closes the batch after the action scheduler and other components tick.
Telemetry added in `initTick()` or `playTick()` goes into the next batch.

### Deploying with YB

Open or sync the project in Android Studio. The myrelib YB plugin generates
**Sloth Push** and **Full Push** automatically. The launcher uses Python 3.

On a new computer, configure the hub Wi-Fi once with
`java -jar .gradle/myrelib/yb.jar config --ssid <SSID> --password <PASSWORD>`.
To pair this computer for Sloth HTTP hot loads, run
`java -jar .gradle/myrelib/yb.jar push full --adb` once.
