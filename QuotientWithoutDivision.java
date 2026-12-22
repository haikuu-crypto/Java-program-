import java.util.Scanner;

public class QuotientWithoutDivision {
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
            int quotient = 0;

            while (a >= b) {
                a -= b;
                quotient++;
            }

            if ((dividend < 0) != (divisor < 0)) quotient = -quotient;
            System.out.println("Quotient: " + quotient);
        }
    }
}
