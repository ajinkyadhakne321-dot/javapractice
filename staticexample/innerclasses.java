package staticexample;

// public class innerclasses {
//     static class test{
//         static String name;
//         public test(String name) {
//             test.name = name;
//         }
//     }

//     public static void main(String[] args) {
//         test t1 = new test("Alice");
//         test t2 = new test("Bob");
//         System.out.println(t1.name);
//         System.out.println(t2.name);
//         System.out.println(t);

//     }
// }


// outside class cannot be satic
public  class innerclasses {
    // only inside class can be static 
    // class Test{
    static class Test{
        String name;

        public Test(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        
        // Test t1 = new Test("Alice"); // this is showing error because we cannot create object of non static inner class in static context because non static inner class is associated with object of outer class and to create object of non static inner class we need object of outer class but here we are trying to create object of non static inner class in static context without creating object of outer class so it is showing error
        // Test t2 = new Test("Bob"); // we can solve this error by creating object of outer class and then using that object to create object of inner class like this: innerclasses outer = new innerclasses(); Test t1 = outer.new Test("Alice"); Test t2 = outer.new Test("Bob");
        // System.out.println(t1.name);
        // System.out.println(t2.name);

        //solved error will be like
        // innerclasses outer = new innerclasses();
        // Test t1 = outer.new Test("Alice");
        // Test t2 = outer.new Test("Bob");
        // System.out.println(t1.name);
        // System.out.println(t2.name);

        // there is also another way to run this class by creating test class static
        Test t1 = new Test("Alice"); //here it is not showing any. error beac
        Test t2 = new Test("Bob"); 
        System.out.println(t1.name);
        System.out.println(t2.name);
    }
}
// outside class cannot be satic beacuse static is used to indicate that a member belongs to the class rather than to any specific instance of the class and outside
// static class a {

// }


    