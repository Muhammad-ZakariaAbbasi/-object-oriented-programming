package oop.polymorphism;

public class Main {
    public static void main(String[] args) {
         Person p=new Father();
      Father f=new Father();
    p.role();
    Person p2=new Mother();
p2.role();
f.salary(10,10);
f.salary(55.5,130.5);

    }

}
