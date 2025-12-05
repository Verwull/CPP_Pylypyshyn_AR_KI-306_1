package lab2.src.KI306.Pylypyshyn.Lab2;

public class AudioPlayerApp {

    public static void main(String[] args) {
        try {
            AudioPlayer player = new AudioPlayer(80);

            player.play();
            player.volumeUp();
            player.volumeUp();
            player.nextTrack();
            player.useBattery();
            player.pause();
            player.volumeDown();
            player.stop();

            System.out.println("Volume: " + player.getVolume());
            System.out.println("Battery: " + player.getBatteryLevel());

            player.dispose();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
