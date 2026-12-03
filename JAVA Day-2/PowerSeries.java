import java.util.Scanner;
public class PowerSeries {
    int x, n;
    PowerSeries(int a, int b) {
        x = a;
        n = b;
    }
    void display() {
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.print(x);
            } else {
                System.out.print(" , " + x + "^" + i);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        int x = sc.nextInt();
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        PowerSeries obj = new PowerSeries(x, n);
        obj.display();
    }
}
