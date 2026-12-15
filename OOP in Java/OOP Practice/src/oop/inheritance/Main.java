package oop.inheritance;


public class Main {
    public static void main(String[] args) {
//Hirarchical Inheritance
       Car obj1 = new Car(); 
        Bus obj2 = new Bus(); 

  //Inheritance 
          Animal a;
       

     a=new Dog();
     a.sound();
     a=new Cat();
     a.sound();
     a=new Cow();
     a.sound();


    }
   
//Types Of Inheritance

      //  Single Inheritance::Creating object of subclass invokes base class constructor
         Car car=new Car();
         // Multilevel Inheritance
Car2 car2=new Car2();
}
