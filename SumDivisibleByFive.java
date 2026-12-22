import java.util.Scanner;

public class SumDivisibleByFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter M and N: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int sum = 0;

        for (int i = m; i <= n; i++) {
            if (i % 5 == 0) sum += i;
        }

        System.out.println("Sum: " + sum);
    }
}
