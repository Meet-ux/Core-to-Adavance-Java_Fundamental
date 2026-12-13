//Access Modifier In Java
class C1{                        // ACCESS_MODIFIER      SAME_CLASS       SAME_PACKAGE       SUBCLASS        EVERYWHERE
    public int x = 56;           //    PUBLIC               YES;              YES;              YES;                YES
    protected  int y = 78;       //    PROTECTED            YES;              YES;              YES;                NO
    int z = 30;                  //    DEFAULT              YES;              YES;              NO;                 NO
    private int a = 25;          //    PRIVATE              YES               NO;               NO;                 NO
    void meth1(){
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(a);
    }
}
public class tut66 {
    public static void main(String[] args) {
            C1 obj  = new C1();
            obj.meth1();//Running inside same class
    }
}
