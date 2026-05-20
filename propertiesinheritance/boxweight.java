package propertiesinheritance;
// extends keyword is used to create a child class which inherits the properties and methods of the parent class
public class boxweight extends box {
    double weight;

    public boxweight() {
        super(); // Calls the default constructor of the parent class use to initilize values present in the parent class
        this.weight = -1;
    }

    public boxweight(double l, double w, double h, double weight) {
        super(l, w, h); // Calls the parameterized constructor of the parent class
        this.weight = weight;
    }

    public boxweight(boxweight old) {
        super(old); // Calls the copy constructor of the parent class
        this.weight = old.weight;
    }

}