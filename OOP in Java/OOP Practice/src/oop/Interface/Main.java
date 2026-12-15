package oop.Interface;

public class Main {
    public static void main(String[] args) {
        Shape s1=new Circle(5);
Shape s2=new Rectangle(5,5);
      System.out.println("Area of Circle is " +""+s1.calculateArea());
System.out.println("Area of Rectangle  is " +""+s2.calculateArea());

    }
}
