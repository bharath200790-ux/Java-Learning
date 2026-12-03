import java.util.Scanner;
public class hexatodecimal {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first hexadecimal number: ");
        String a = sc.nextLine();
        System.out.print("Enter second hexadecimal number: ");
        String b = sc.nextLine();
        int num1 = Integer.parseInt(a, 16);
        int num2 = Integer.parseInt(b, 16);
        int sub = num1 - num2;
        System.out.println("Subtraction in Decimal: " + sub);
        sc.close();
    }
}
