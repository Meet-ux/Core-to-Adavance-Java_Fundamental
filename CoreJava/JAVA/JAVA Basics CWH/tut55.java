interface Bicycle{
        public int a = 45;
        public void speedup(int increment);
        public void brake(int decrement);
}
interface Horn{
    public void HornKG3();
    public void HornKGF();
}

class Avon implements Bicycle,Horn{
    public void speedup(int increment){
        System.out.println("speedup");
    }

    public void brake(int decrement){
        System.out.println("brake");
    }

    public void HornKG3(){
        System.out.println("PEE PEEE KABHI KHUSHI KABHI GHAM");
    }

    public void HornKGF() {
        System.out.println("ROCKY BHAI");
    }
}
public class tut55 {
    public static void main(String[] args) {
        Avon obj = new Avon();
        obj.speedup(7);
        obj.brake(7);
        obj.HornKGF();
        obj.HornKG3();
        //obj.a = 54; Not Possible
        System.out.println(obj.a);
    }
}
