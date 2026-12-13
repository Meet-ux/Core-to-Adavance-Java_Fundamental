public class tut31{
    static int logic(int a , int b ){
        int c ;
        if(a>b){
            c = a+b;
        }
        else{
            c = (a+b*5);
        }
        return c;
    }
    public static void main(String[] args){
            tut31 obj = new tut31();
            //Without object creation non-static methood cannot be able to run in static methood
            int x = 1;
            int y = 2;
            int z = obj.logic(x,y);


            int a = 5;
            int b = 3;
            int c = logic(a,b);

        System.out.println(z+" "+c);
    }
}