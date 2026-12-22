import java.util.Scanner;

public class RemainderWithoutOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend and divisor: ");
        int dividend = sc.nextInt();
        int divisor = sc.nextInt();

        if (divisor == 0) {
            System.out.println("Division by zero is not possible");
        } else {
            int a = Math.abs(dividend);
            int b = Math.abs(divisor);

            while (a >= b) {
                a -= b;
            }

            if (dividend < 0) a = -a;
            System.out.println("Remainder: " + a);
        }
    }
}
