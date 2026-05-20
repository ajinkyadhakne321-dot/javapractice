package staticexample;

public class Main {
    public static void main(String[] args) {
        human h1 = new human(25, "Alice", 50000, true);
        human h2 = new human(30, "Bob", 60000, false);
        human h3 = new human(35, "Charlie", 70000, true);
        System.out.println(h1.population);
        System.out.println(h2.population);
        System.out.println(h3.population);

        
        Main obj = new Main();
        obj.greeting(); 
        

    }
      //somthing which is not static is belong to object
    void greeting() {
        fun(new Main());
        System.out.println("Hello");
    }


    //if h3 is called h1 & h2 will be checked before and they will be created and then 
    // h3 will be created so population will be 3

    // //this is not dependant on object
    static void fun(Main main) {
    // //you cant use this beacuse this requires an instance of the class
    // but the function you are using it it does not depend on instances
    // you cannot access non static stuff without referencing their reference in a static context
    //    HENCE HERE I AM REFERENCING THEIR INSTANCES

        Main obj = new Main();
        obj.greeting(); // you can use this beacuse you required instance of the class
    }

    // //we konw that somthing which is not static is belong to object
    // void greeting() {
    //     System.out.println("Hello");
    // }
}
    