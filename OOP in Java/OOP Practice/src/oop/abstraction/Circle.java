package oop.abstraction;

public class Circle extends Shape {
    double radius;

    public Circle(double radius,String color){
this.radius=radius;
super(color);
    }
    @Override
    double area(){
        return Math.PI * Math.pow(radius, 2);
    }
    public String toString(){
        return "Color of Circle is "+" "+super.getColor()+"and Area is :"+area();
    }
}
