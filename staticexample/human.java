package staticexample;

public class human {
   int age;
   String name;
   int salary;
   boolean Married;
   static long population;

   static void message() {
   System.out.println("Hello");
   //System.out.println(this.age); // you cannot use this because this is a reference variable which is used to
   //  refer to the current object and static method does not belong to any object it belongs to the class so it cannot use this keyword

    
   }

   public human(int age, String name, int salary, boolean Married) {
       this.age = age;
       this.name = name;
       this.salary = salary;
       this.Married = Married;

        human.population +=1; // to access static variable we can use class name or object reference but it is recommended to use class name
       // this.population +=1; // this also works but it is not recommended to use object

       //human.population =1; // population vlue by default is 0 and it is shared
       //  by all the objects of the class so when we create an object it will increment the population by 1
   }
}

