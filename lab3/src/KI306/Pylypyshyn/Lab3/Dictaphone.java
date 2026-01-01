package lab3.src.KI306.Pylypyshyn.Lab3;

import java.io.FileNotFoundException;

/**
 * Dictaphone class implements recording device
 */
public class Dictaphone extends AbstractAudioDevice implements Recordable {

    private int batteryLevel;
    private boolean isRecording;

    public Dictaphone() throws FileNotFoundException {
        super();
        batteryLevel = 100;
        isRecording = false;
    }

    public void chargeBattery() {
        batteryLevel = 100;
        fout.println("Battery fully charged");
        fout.flush();
    }

    @Override
    public void startRecording() {
        if (isOn && batteryLevel > 0) {
            isRecording = true;
            batteryLevel--;
            fout.println("Recording started");
        } else {
            fout.println("Recording failed: device off or battery empty");
        }
        fout.flush();
    }

    @Override
    public void stopRecording() {
        isRecording = false;
        fout.println("Recording stopped");
        fout.flush();
    }

    @Override
    public void showStatus() {
        fout.println("Power: " + isOn);
        fout.println("Battery: " + batteryLevel);
        fout.println("Recording: " + isRecording);
        fout.flush();
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}
