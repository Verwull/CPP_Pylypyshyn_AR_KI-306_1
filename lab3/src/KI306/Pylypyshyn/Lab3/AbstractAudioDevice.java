package lab3.src.KI306.Pylypyshyn.Lab3;

import java.io.*;

/**
 * Abstract superclass for all audio devices
 */
public abstract class AbstractAudioDevice {

    protected boolean isOn;
    protected PrintWriter fout;

    public AbstractAudioDevice() throws FileNotFoundException {
        isOn = false;
        fout = new PrintWriter(new File("DictaphoneLog.txt"));
    }

    public void powerOn() {
        isOn = true;
        fout.println("Device powered ON");
        fout.flush();
    }

    public void powerOff() {
        isOn = false;
        fout.println("Device powered OFF");
        fout.flush();
    }

    /** Abstract method that must be implemented by subclasses */
    public abstract void showStatus();

    /** Correct resource closing */
    public void dispose() {
        fout.close();
    }
}
