package oop.abstraction;

public class Main {
    public static void main(String[] args) {
        TV remote=new TVRemote();
        remote.turnOn();
        remote.turnOff();

        Shape s1=new Circle(10, "Red");
        Shape s2=new Rectangle(10, 10, "Yellow");
        System.out.println( s1.toString());
        System.out.println(s2.toString());
       
        
    }
}
