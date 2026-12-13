
public class tut14 {
    public static void main(String[] args) {
//        String name2 = new String("MEET");
        String name = "PRAJAPAT";
        System.out.println(name);
        System.out.println("Length :- " + name.length());                                                               //Will Print the Length of name


        System.out.println("lowercase :- " + name.toLowerCase());                                                       //Will Print the Lower case of name


        System.out.println("UPPERCASE :- " + name.toUpperCase());                                                       //Will Print the Uppercase of name


        System.out.println("Substring :- " + name.substring(3));                                              //Will Print the substring from index 3 of name


        System.out.println("Replaced :- " + name.replace("PRA" , "MA"));                               //Will Print replacement


        System.out.println("StartsWith :- " + name.startsWith("PRA"));


        System.out.println("EndsWith :- " + name.endsWith("PRA"));


        System.out.println("CharAt 4 :- " + name.charAt(4));


        System.out.println("IndexOf P :- " + name.indexOf('P'));


        System.out.println("IndexOf T start checking from 6 :- " + name.indexOf('T',6));                                  //Index of 'T' starts checking from 6 skips all previous indexes of 6


        System.out.println("LastIndexOf A:- " + name.lastIndexOf('A'));                                             //Index of A starts checking from 6 skips all previous indexes of 6


        System.out.println("LastIndexOf A only till 5 index of string: - " + name.lastIndexOf('A',5));               //Index of A starts checking from 1 till 5 skips all  indexes after 5


        System.out.println("String equals to  \"PRAJAPAT\":-" + name.equals("PRAJAPAT"));


        System.out.println("String equals to :-" + name.equalsIgnoreCase("PraJApat"));
    }
}