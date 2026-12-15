package oop.basics;

public class Car {
    String make;
    int model;
    String Variant;

    Car(){
        System.out.println("This is Default constructor");
    }
        // Parameterized Constructor

    public Car( String make,int model,String Variant){
        this.make=make;
        this.model=model;
        this.Variant=Variant;

    }
    //Copy Constructor
    public Car(Car obj2){
        this.make=obj2.make;
        this.model=obj2.model;
        this.Variant=obj2.Variant;

    }
   

    public void Start(){

        System.out.println("Make of Car is"+" " + make + 
        "   " + "Model of Car is" + " " + model + " " + 
        "Variant of Car is " + Variant);
    }

}
