//practice set
public class tut15
{
    public static void main(String[] args)
    {
        String name  = "    MEET    ";
        String name2 = "PRAJAPAT";
        System.out.println(name.toLowerCase());
        System.out.println(name.replaceAll(" ","_"));
        String letter = "Dear name,Thanks a lot";
        System.out.println(letter.replace("name",name2));
        System.out.println(name.contains("   "));
        System.out.println(name2.contains("  "));
    }
}