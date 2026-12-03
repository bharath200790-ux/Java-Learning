import java.util.Scanner;
public class binarytooctal{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st binary number:");
        String a = sc.nextLine();
        System.out.println("Enter 2nd binary number:");
        String b = sc.nextLine();
        int num1 = Integer.parseInt(a,2);
        int num2 = Integer.parseInt(b,2);
        int sum = num1 + num2;
        int octal = Integer.parseInt(Integer.toOctalString(sum));
        System.out.println("Sum of binary numbers in octal is: " + octal);
        sc.close();
    }
} 