package oop.basics;

public class Dog {
    String name;
    String color;
    String eyeColor;
    double lenght;
    double height;
    public Dog(String name, String color,String eyeColor,double length, double height){
this.name=name;
this.color=color;
this.eyeColor=eyeColor;
this.lenght= length;
this.height= height;
    }
    public void getname(){
System.out.println("Name is" +" "+ name);
    }
     public void getColor(){
System.out.println("Color is" +" "+ color);
    }
     public void eyeColor(){
System.out.println("EyeColor is is" +" "+ eyeColor);
    }
 public void getlength(){
System.out.println("Length is" +" "+ lenght);
    }
     public void getheight(){
System.out.println("height is" +" "+ height);
    }
}
