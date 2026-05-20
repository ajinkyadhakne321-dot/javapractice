package singleton;

public class main {
    public static void main(String[] args) {
        singleton obj = singleton.getInstance(); // this will show error because constructor is private and we cannot create object of the class outside the class but we can create object of the class inside the class and we can return that object to the outside world using a static method like getInstance() method which is shown in singleton class
        singleton obj1 = singleton.getInstance();
        singleton obj2 = singleton.getInstance();

        //all three reference variables are pointing to the same object of the class because we have created only one object of the class and all three reference variables are pointing to that object of the class so when we print the reference variable it will print the same memory address of the object of the class which is created by the getInstance() method and all three reference variables are pointing to that object of the class so it will print the same memory address of the object of the class which is created by the getInstance() method
       
    }
}