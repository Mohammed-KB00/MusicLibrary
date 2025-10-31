public class CDPlayer extends AudioPlayer{
//    public CDPlayer(int volume) {
//        super(volume);
//    }
    private String cdTitle;

    public CDPlayer(String cdTitle) {
        this.cdTitle = cdTitle;
    }

    @Override
    public void play() {
        System.out.println("CD is playing" + cdTitle);

    }

    @Override
    public  void pause(){
        System.out.println("CD is paused" + cdTitle);
    }

    @Override
    public void stop() {
        System.out.println("CD is stopped" + cdTitle);

    }
}
