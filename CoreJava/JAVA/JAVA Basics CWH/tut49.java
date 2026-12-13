//Suppose phone as Nokia 1133 old keypad phone and smartphone as Samsung touchscreen

class Phone{
    void call(){
        System.out.println("Calling to friend in phone");
    }
    void time(){
        System.out.println("Time is 4:PM in phone");
    }
    void text(){
        System.out.println("Texting to friend in phone");
    }
}

class Smartphone extends Phone{
    void  browse(){
        System.out.println("Browsing on internet in smartphone");
    }
    void  scroll_reels(){
        System.out.println("Scrolling reels in smartphone");
    }
}
public class tut49 {
    public static void main(String[] args) {
        //Let make object with refrence of phone but it will be object of the smartphone
        Phone obj = new Smartphone();

        //Calling Methoods of the Class Phone
        obj.call();
        obj.time();
        obj.text();

        //Calling derived class methood is not possible
        //obj.browse();                                                        This is not possible because object has refrence of base class and object of child class so it can't call methoods of smartphone
        //obj.scroll_reels();
    }
}
