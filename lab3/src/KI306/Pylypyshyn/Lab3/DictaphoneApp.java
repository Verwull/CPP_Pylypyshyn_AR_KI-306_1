package lab3.src.KI306.Pylypyshyn.Lab3;

/**
 * Driver class for Dictaphone
 */
public class DictaphoneApp {

    public static void main(String[] args) {
        try {
            Dictaphone dict = new Dictaphone();

            dict.powerOn();
            dict.startRecording();
            dict.showStatus();
            dict.stopRecording();
            dict.chargeBattery();
            dict.showStatus();
            dict.powerOff();

            dict.dispose();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
