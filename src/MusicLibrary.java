import java.util.ArrayList;
import java.util.List;


public class MusicLibrary {
    private List<Playable> tracks;

//    public MusicLibrary(ArrayList<Playable> musicList) {
//        this.tracks = musicList;
//    }

    public MusicLibrary() {
        this.tracks = new ArrayList<>();
    }

    public void addTrack(Playable music) {
        tracks.add(music);
        System.out.println("track " + music + " added Successfully");
    }

    public void musicStart() {
        for (Playable track : tracks) {
            track.play();
        }
    }

    public void musicPaused(){
        for (Playable track : tracks){
            track.pause();
        }
    }

    public void musicStopped(){
        for (Playable track : tracks){
            track.pause();
        }
    }
}
