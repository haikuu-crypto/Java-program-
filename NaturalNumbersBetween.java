import java.util.Scanner;

public class NaturalNumbersBetween {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter M and N: ");
        int m = sc.nextInt();
        int n = sc.nextInt();

        for (int i = m; i <= n; i++) {
            System.out.print(i + " ");
        }
    }
}
