package Task1;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        BankAccount b1=new BankAccount(1, "Zakaria", 5000, "Current");
        BankAccount b2=new BankAccount(2, "Abbasi", 400, "Current");

int choice;
do{
System.out.println(".........................Bank Menu.......................");
System.out.println("1.Deposit Money");
System.out.println("2.Withdraw Money");
System.out.println("3.Check Balance");
System.out.println("4.Display Account Info");
System.out.println("5.Exit");
System.out.println("Enter Choice:");
choice=sc.nextInt();


switch(choice){
case 1:
    System.out.println("Enter Amount to Deposit");
    double depositAmount=sc.nextDouble();
    b1.deposit(depositAmount);
break;
 case 2:
        System.out.println("Enter Amount to Withdraw");
    double withdrawAmount=sc.nextDouble();
    b1.Withdraw(withdrawAmount);
break;

case 3:
b1.CheckBalance();
break;
case 4:
    System.out.println("Account 1 Details");
    b1.displayAccountInfo();
      System.out.println("Account 2 Details");
    b2.displayAccountInfo();
     case 5:
        System.out.println("Thank you for using ");
default:
    System.out.println("Invalid Choice!");

}


}while (choice!=5);
    sc.close();
}
    
}
