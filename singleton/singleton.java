package singleton;
// class which can create only one object
// constructor is somthing which create
public class singleton {
    private static singleton instance;// you can use private only in
    //private class is static beacuse

    private singleton() {}
   //creating function that can give you instance
    public static singleton getInstance() { //made it static to access in other classs called main
        if (instance == null) {
            // if instance is null then only create object of the class because we want to create only one object of the class and if instance is not null then return the existing object of the class
            instance = new singleton();
        }
        return instance;
    }
}