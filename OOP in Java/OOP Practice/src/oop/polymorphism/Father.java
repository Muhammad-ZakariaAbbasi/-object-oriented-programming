package oop.polymorphism;

public class Father  extends Person {
    
    @Override
    void role() {
        System.out.println("I am a Father");
    }

   // @Overloading
   void salary(int bonus,int basic){
        
        System.out.println(bonus+basic); 
    }
     void salary(double bonus,double basic){
        //
  System.out.println(bonus+basic); 
    }
}
