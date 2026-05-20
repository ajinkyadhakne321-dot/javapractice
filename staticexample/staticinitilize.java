package staticexample;

//this is demo to show initilisation of static variable and static block
public class staticinitilize {
    static int a = 10; //initilized at the time of declaration
    static int b;//not initilized at the time of declaration initilized in static block


    static {
        System.out.println("Static block is called");
        b = a * 5; //initilized in static block it will run once, when the first obj is creatwd i.e. when the class is loaded for the first time
    }

    public static void main(String[] args) {
        staticinitilize obj = new staticinitilize(); // this will create an object of the class and it will call the static block and initilize the static variable b
        System.out.println(a + " " + b);

        staticinitilize.b += 10; // you can access static variable using class name
        
        System.out.println(a + " " + b);

        
        staticinitilize obj2 = new staticinitilize();
        System.out.println(a + " " + b);//here i created obj2 for no reason but to show that static variable is
        //  shared among all the objects of the class so when i change the value of b using obj2 it will change for all the objects of the class 



    
    }


}
