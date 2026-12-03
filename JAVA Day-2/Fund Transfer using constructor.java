
class FundTransfer {
    long senderAccNo;
    double balance;
    FundTransfer(long senderAccNo, double balance) {
        this.senderAccNo = senderAccNo;
        this.balance = balance;
    }
    public void transfer(long accNo, double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("NEFT Transfer Successful");
            System.out.println("Receiver Account: " + accNo);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Remaining Balance: Rs." + balance);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
    public void transfer(String accNo, double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("RTGS Transfer Successful");
            System.out.println("Receiver Account: " + accNo);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Remaining Balance: Rs." + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    public void transfer(long accNo, double amount,
                         boolean isImmediate) {
        if (isImmediate) {
            double fee = 5.0;
            double gst = fee * 18 / 100;
            double totalCharges = fee + gst;
            double totalDebit = amount + totalCharges;
            if (totalDebit <= balance) {
                balance -= totalDebit;
                System.out.println("IMPS Transfer Successful");
                System.out.println("Receiver Account: " + accNo);
                System.out.println("Transfer Amount: Rs." + amount);
                System.out.println("Transaction Fee: Rs." + fee);
                System.out.println("GST: Rs." + gst);
                System.out.println("Total Debit: Rs." + totalDebit);
                System.out.println("Remaining Balance: Rs." + balance);
            } else {
                System.out.println("Insufficient Balance");
            }
        } else {
            transfer(accNo, amount);
        }
    }
    public void transfer(String mobileNo, int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNo);
            System.out.println("Transfer Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Remaining Balance: Rs." + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    public void displayBalance() {
        System.out.println("Current Balance: Rs." + balance);
    }
}
public class Main {
    public static void main(String[] args) {
        FundTransfer ft =
                new FundTransfer(1111111111L, 50000.0);
        System.out.println("Sender Account: 1111111111");
        ft.displayBalance();
        System.out.println("\n");
        ft.transfer(2222222222L, 5000.0);
        ft.transfer("3333333333", 10000.0);
        System.out.println("\n");
        ft.transfer(4444444444L, 2000.0, true);
        System.out.println("\n");
        ft.transfer(5555555555L, 3000.0, false);
        System.out.println("\n");
        ft.transfer("9876543210", 1500);
        System.out.println("\n");
        ft.displayBalance();
    }
}
