package meetdetails;

public class Rollnumber {
                                                // ACCESS_MODIFIER      SAME_CLASS       SAME_PACKAGE       SUBCLASS        EVERYWHERE
        public int x = 56;                      //    PUBLIC               YES;              YES;              YES;                YES
        protected  int y = 78;                  //    PROTECTED            YES;              YES;              YES;                NO
        int z = 30;                             //    DEFAULT              YES;              YES;              NO;                 NO
        private int a = 25;                     //    PRIVATE              YES               NO;               NO;                 NO
    
    public static void main(String[] args) {
        System.out.println("Roll_Number class in MEETDETAILS package");
        System.out.println("Roll number is 56");
}
}
