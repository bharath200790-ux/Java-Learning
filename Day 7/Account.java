class Account{
    static int annualInterest=6;
    int accountNumber;
    double balance;
    double interestamt;
    Account(int accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    void calculateInterest(){
        interestamt=(balance*annualInterest)/100;
        display();
    }
    static void setInterest(int inter){
        annualInterest=inter;
    }
    void display(){
        System.out.println("Account Details");
        System.out.println("Account number :"+accountNumber);
        System.out.println("Balance :"+balance);
        System.out.println("Interest rate :"+annualInterest+"%");
        System.out.println("Interest amount :"+interestamt);
        System.out.println("-----------*********-------------");
    }
}
public class BankInterest {
    public static void main(String[] args) {
        Account a1=new Account(101,10000);
        a1.display();
        Account a2=new Account(102,15000);
        a2.display();
        System.out.println("Interest Calculated \n");
        a1.calculateInterest();
        a2.calculateInterest();
        Account.setInterest(8);
        a1.calculateInterest();
        a2.calculateInterest();
    }
}