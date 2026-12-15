package Task1;

public class BankAccount {
  private  int accountNo;
  private  String accountHolderName;
   private double balance;
  private  String accountType;
    public BankAccount(int accountNo,
    String accountHolderName,
    double balance,
    String accountType){
this.accountNo=accountNo;
this.accountHolderName=accountHolderName;
this.balance=balance;
this.accountType=accountType;

    }
    public void setaccountNo(int accountNo){
        this.accountNo=accountNo;


    }
   public int getaccountNo(){
    return accountNo;

   }
  
     public void setaccountHolderName(String accountHolderName){
        this.accountHolderName=accountHolderName;


    }
    public String getaccountHolderName(){
    return accountHolderName;

   }
   public void setBalance(double balance){
this.balance=balance;
   }
 public double getaccountBalance(){
    return balance;

   }
   public void setAccountType(String accountType){
this.accountType=accountType;
   }
   public String getAccountType(){
    return accountType;
   }
     public void deposit(double amount){
        if(amount>0){
balance+=amount;
System.out.println("Your Amount is deposited");
        }
        else{
            System.out.println("Invalid Amount");
        }

     }

    public void Withdraw(double amount){
if(amount>0 && amount <=balance){
    balance-=amount;
    System.out.println("Amount withdrawn");
}
else{
 
  System.out.println("Insufficent Balance!Sorry");
}

    } 
    public void CheckBalance(){
        System.out.println("Your Current Balance is " +  balance);
    }
public void displayAccountInfo(){
    System.out.println("Account No is " + accountNo+"Account Holder Name is "+
    accountHolderName+"Account Balance is " + balance+"Account Type is"+accountType);
}
        }
    

