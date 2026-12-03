
class FundTransfer {
    void transfer(long accNo, double amount) {
        System.out.println(" NEFT TRANSFER ");
        System.out.println("Account Number: " + accNo);
        System.out.println("Transfer Amount: Rs." + amount);
        System.out.println("Transaction Fees: Rs.0");
        System.out.println("NEFT Transfer Successful");
    }
    void transfer(long accNo, double amount,
                  boolean isImmediate) {
        if (isImmediate == true) {
            double fee = 5;
            double gst = fee * 18 / 100;
            double totalFee = fee + gst;
            double totalAmount = amount + totalFee;
            System.out.println(" IMPS TRANSFER ");
            System.out.println("Account Number: " + accNo);
            System.out.println("Transfer Amount: Rs." + amount);
            System.out.println("Transaction Fees: Rs." + fee);
            System.out.println("GST (18%): Rs." + gst);
            System.out.println("Total Deduction: Rs." + totalAmount);
            System.out.println("IMPS Transfer Successful");

        } else {
            transfer(accNo, amount);
        }
    }
    void transfer(String mobileNumber, int amount) {
        System.out.println(" MOBILE WALLET TRANSFER ");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Transfer Amount: Rs." + amount);
        System.out.println("Mobile Wallet Transfer Successful");
    }
    public static void main(String[] args) {
        FundTransfer ft = new FundTransfer();
        ft.transfer(9876543210L, 5000.0);
        System.out.println();
        ft.transfer(9876543210L, 5000.0, true);
        System.out.println();
        ft.transfer(9876543210L, 3000.0, false);
        System.out.println();        ft.transfer("9876543210", 2000);
    }
}
