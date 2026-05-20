package propertiesinheritance;

public class box {
    double l;
    double w;
    double h;
//child class are basically the properties of the parent class but they can also have their own properties and methods
// box(){} is used to create a default constructor which will be called when we create an object without passing any parameters
    box (){ //this is a default constructor which will be called when we create an object without passing any parameters
        super();//why it is not showing error without passing any parameter beacuse the default constructor of the parent class is called automatically when we create an object of the child class without passing any parameters
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    // cube these are the properties of the cube class which is a child class of the box class
    box (double side){
        this.l = side;
        this.w = side;
        this.h = side;
    }

    public box(double l, double w, double h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }

    box (box old){
        this.l = old.l;
        this.w = old.w;
        this.h = old.h;
    }
    public void information(){
        System.out.println("running the box");
    }
    }

