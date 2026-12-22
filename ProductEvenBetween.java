import java.util.Scanner;

public class ProductEvenBetween {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter M and N: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        long product = 1;

        for (int i = m; i <= n; i++) {
            if (i % 2 == 0) product *= i;
        }

        System.out.println("Product: " + product);
    }
}
