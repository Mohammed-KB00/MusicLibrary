//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        MusicLibrary Library = new MusicLibrary();

        MP3Player mp3 = new MP3Player("song1.mp3");
//        Library.addTrack(new MP3Player("Hello"));
        Library.addTrack(mp3);
        Library.musicStart();
        Library.musicPaused();



    }
}