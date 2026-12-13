interface camera2{
    void recordVideo();
    void clickPhotos();
    default void record4k(){//We cant change the interface after implementing it because the classes using will disrupted so using defualt methoods in interface we can declare methoods and do changes
        System.out.println("Recording4k videos....");
    }
}

interface wifi2{
    String[] getnetworks();
    String connectonetwork(String networks);
}

class phone2{
    void MakeCall(){
        System.out.println("Calling.........");
    };
    void ReceiveCall(){
        System.out.println("Receiving...");
    };
}

class SMARTPHONE2 extends phone2 implements camera2  , wifi2{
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
public class tut59 {
    public static void main(String[] args) {
        camera2 camApp = new SMARTPHONE2();//Just like Dynamic Dispatch Refrence of Camera2 so it can only call the methoods of camera2
        wifi2 wifiApp = new SMARTPHONE2();

        camApp.recordVideo();
        camApp.clickPhotos();
//        A32.MakeCall();
//        A32.ReceiveCall();
//        A32.record4k();
//        A32.clickPhotos();
//        A32.recordVideo();


    }
}
