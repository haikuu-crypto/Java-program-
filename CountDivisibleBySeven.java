import java.util.Scanner;

public class CountDivisibleBySeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter M and N: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int count = 0;

        for (int i = m; i <= n; i++) {
            if (i % 7 == 0) count++;
        }

        System.out.println("Count: " + count);
    }
}
