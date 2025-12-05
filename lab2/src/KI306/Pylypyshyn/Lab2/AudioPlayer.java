package lab2.src.KI306.Pylypyshyn.Lab2;

import java.io.*;

public class AudioPlayer {

    private Track track;
    private VolumeControl volume;
    private Battery battery;
    private PlayState state;
    private PrintWriter fout;

    public AudioPlayer() throws FileNotFoundException {
        track = new Track();
        volume = new VolumeControl();
        battery = new Battery();
        state = PlayState.STOPPED;
        fout = new PrintWriter(new File("AudioPlayerLog.txt"));
    }

    public AudioPlayer(int batteryLevel) throws FileNotFoundException {
        track = new Track();
        volume = new VolumeControl();
        battery = new Battery(batteryLevel);
        state = PlayState.STOPPED;
        fout = new PrintWriter(new File("AudioPlayerLog.txt"));
    }

    public void play() {
        state = PlayState.PLAYING;
        fout.println("Music is playing");
        fout.flush();
    }

    public void stop() {
        state = PlayState.STOPPED;
        fout.println("Music is stopped");
        fout.flush();
    }

    public void pause() {
        state = PlayState.PAUSED;
        fout.println("Music is paused");
        fout.flush();
    }

    public void volumeUp() {
        volume.increase();
        fout.println("Volume increased: " + volume.getVolume());
        fout.flush();
    }

    public void volumeDown() {
        volume.decrease();
        fout.println("Volume decreased: " + volume.getVolume());
        fout.flush();
    }

    public void nextTrack() {
        track.next();
        fout.println("Next track selected");
        fout.flush();
    }

    public int getVolume() {
        return volume.getVolume();
    }

    public int getBatteryLevel() {
        return battery.getLevel();
    }

    public void useBattery() {
        battery.discharge();
        fout.println("Battery level: " + battery.getLevel());
        fout.flush();
    }

    public void dispose() {
        fout.close();
    }
}

enum PlayState {
    PLAYING, PAUSED, STOPPED
}

class Track {
    private int trackNumber = 1;

    public void next() {
        trackNumber++;
    }
}

class VolumeControl {
    private int volume = 5;

    public void increase() {
        if (volume < 10)
            volume++;
    }

    public void decrease() {
        if (volume > 0)
            volume--;
    }

    public int getVolume() {
        return volume;
    }
}

class Battery {
    private int level;

    public Battery() {
        level = 100;
    }

    public Battery(int lvl) {
        level = lvl;
    }

    public void discharge() {
        if (level > 0)
            level--;
    }

    public int getLevel() {
        return level;
    }
}
