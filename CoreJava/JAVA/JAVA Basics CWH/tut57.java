interface camera{
    void recordVideo();
    void clickPhotos();
    default void record4k(){//We cant change the interface after implementing it because the classes using will disrupted so using defualt methoods in interface we can declare methoods and do changes
        System.out.println("Recording4k videos....");
    }
}

interface wifi{
    String[] getnetworks();
    String connectonetwork(String networks);
}

class phone{
    void MakeCall(){
        System.out.println("Calling.........");
    };
    void ReceiveCall(){
        System.out.println("Receiving...");
    };
}

class SMARTPHONE extends phone implements camera  , wifi{
    public void recordVideo(){
        System.out.println("Recording.........");
    };
    public void clickPhotos(){
        System.out.println("Clicking PHOTOS.........");
    };
    public String[] getnetworks(){
        String[]  networks =  {"SamsungA32" , "HappyWifi" , "Meet5g"};
        for(String element : networks){
            System.out.println(element);
        }
        return networks;
    };
    public String connectonetwork(String network){
        System.out.print("Connecting.........");
        return network;
    };
}
public class tut57 {
    public static void main(String[] args) {
        SMARTPHONE A32 = new SMARTPHONE();
//        A32.MakeCall();
//        A32.ReceiveCall();
//        A32.record4k();
//        A32.clickPhotos();
//        A32.recordVideo();

          A32.getnetworks();
          System.out.println(A32.connectonetwork("SamsungA32"));
    }
}
