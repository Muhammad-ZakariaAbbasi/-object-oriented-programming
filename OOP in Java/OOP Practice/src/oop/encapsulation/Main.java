package oop.encapsulation;

public class Main {
    public static void main(String[] args) {
          Person p1=new Person();
    p1.setName("Zakaria Abbasi");
    System.out.println("Name Of Person is" +p1.getName());


    ATM atm=new ATM();
    atm.setPin(1234);
      System.out.println("Pin is :" +atm.getPin());
    
         atm.settype("Current Account");
  System.out.println("Account Type  :" +atm.getType());
    }


}
