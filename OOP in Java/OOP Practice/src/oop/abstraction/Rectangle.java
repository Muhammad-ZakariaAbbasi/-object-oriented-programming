package oop.abstraction;

public class Rectangle extends Shape {
    double length;
    double width;

    public Rectangle(double length,double width,String color){
        this.length=length;
        this.width=width;
super(color);

    }
    @Override
    public double area(){
return length*width;
    }

     @Override public String toString()
    {
        return "Rectangle color is " +" "+ super.getColor()
            + "and area is : " + area();
    }

}
