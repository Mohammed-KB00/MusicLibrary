public abstract class AudioPlayer implements Playable {
    int volume = 50;

    public void increaseVolume(){
        if (volume > 0){
            volume += 10;
            System.out.println("Volume increased: " + volume);
        }else {
            System.out.println("Volume is at minimum.");
        }
    }

    public void decreaseVolume(){
        if (volume <= 100){
            volume -= 10;
            System.out.println("Volume decreased: " + volume);
        }else {
            System.out.println("Volume is maxed.");
        }
    }


    @Override
    public void pause() {
        System.out.println("the audio is paused");
    }

    public abstract void play();
    public abstract void stop();
}
