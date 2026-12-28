interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class Cars implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS Navigation started");
    }
    public void playMusic(){
        System.out.println("Music Started");
    }
}
public class Main_06{
    public static void main(String[]args){
        Cars obj = new Cars();
        obj.navigate();
        obj.playMusic();
    }
}