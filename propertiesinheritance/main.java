package propertiesinheritance;

public class main {
    public static void main(String[] args) {
        // box b1 = new box();
        // System.out.println(b1.l +" "+ b1.w +" "+ b1.h);

        // box b2 = new box(5);
        // System.out.println(b2.l +" "+ b2.w +" "+ b2.h);

        // box b3 = new box(2, 3, 4);
        // System.out.println(b3.l +" "+ b3.w +" "+ b3.h);

        // box b4 = new box(b3);
        // System.out.println(b4.l +" "+ b4.w +" "+ b4.h);

        // //boxweight is a child class of box and it has its own properties and methods but it
        // // also inherits the properties and methods of the box class by using the super keyword 
        // // we can call the constructor of the parent class and initialize the properties of the parent class in the child class
        // boxweight bw1 = new boxweight();
        // System.out.println(bw1.l +" "+ bw1.w +" "+ bw1.h +" "+ bw1.weight);

        // boxweight bw2 = new boxweight(2, 3, 4, 5);
        // System.out.println(bw2.l +" "+ bw2.w +" "+ bw2.h +" "+ bw2.weight);

        // boxweight bw3 = new boxweight(bw2);
        // System.out.println(bw3.l +" "+ bw3.w +" "+ bw3.h +" "+ bw3.weight);
        // // b1.information();

        box b5 = new boxweight(2, 3, 4, 5); //
        //System.out.println(b5.weight);
        // // This will give an error because the reference variable b5 is of type box and it does not have the property weight which is defined in the boxweight class
        // To access the weight property we need to cast the reference variable b5 to the type boxweight because 
        // the object that b5 is referring to is of type boxweight and it has the property weight defined in it. 
        // So we need to cast the reference variable b5 to the type boxweight to access the weight property. 
        // We can do this by using the following syntax: ((boxweight) b5).weight. This will cast the reference 
        // variable b5 to the type boxweight and then we can access the weight property defined in the boxweight 
        // class. So the correct way to access the weight property is: System.out.println(((boxweight) b5).weight);


        System.out.println(b5.l +" "+ b5.w +" "+ b5.h+" "+ ((boxweight) b5).weight);

        //it is type of reference variable which is used to refer to the object of the class. 
        // The reference variable can be of the type of the class or it can be of the type of the parent class.
        // In this case, the reference variable b5 is of the type box which is the parent class of the boxweight class. 
        // The reference variable b5 is referring to the object of the boxweight class which is created using the constructor of the boxweight class.
        // So the reference variable b5 is of the type box but it is referring to the object of the boxweight class. 
        // This is possible because of the concept of polymorphism in Java which allows a reference variable of the parent class to refer to an object of the child class. 
        // This is also known as upcasting because we are upcasting the reference variable b5 from the type box to the type boxweight. 
        // Upcasting is done automatically by the Java compiler when we assign an object of the child class to a reference variable of the parent class
        

        boxweight b6 = new box(2, 3, 4);// this will give an error because the reference variable b6 is of type boxweight and it does not have the constructor which takes three parameters which is defined in the box class.
    }
}