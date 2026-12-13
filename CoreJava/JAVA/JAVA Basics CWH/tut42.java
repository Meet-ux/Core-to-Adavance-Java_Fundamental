class  Person {
    int id;
    String name;

    //Default Constructor
    Person() {
        id = 45;
        name = "Meet Prajapat";
    }

    //Parametrized Constructor
    Person(int id) {
        this.id = id;
    }

    //Constructor Overloading
    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
    void getter() {
        System.out.println(id);
        System.out.println(name);

    }

}
public class tut42 {
    public static void main(String[] args) {
        Person p1 = new Person(34,"Harry");
        p1.getter();
    }
}
