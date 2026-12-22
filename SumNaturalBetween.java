import java.util.Scanner;

public class SumNaturalBetween {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter M and N: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int sum = 0;

        for (int i = m; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum: " + sum);
    }
}
