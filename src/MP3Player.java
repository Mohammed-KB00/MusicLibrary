public class MP3Player extends AudioPlayer{
    private String fileName = "";

    public MP3Player(String fileName) {
        this.fileName = fileName;
    }


    @Override
    public void play() {
        System.out.println("music is playing " + fileName);
    }

    @Override
    public void pause(){
        System.out.println("music is paused " + fileName);
    }
    @Override
    public void stop() {
        System.out.println("music is paused " + fileName);
    }

}
