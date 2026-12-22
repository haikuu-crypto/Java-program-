import java.util.Scanner;

public class PositionToLetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter position (1-26): ");
        int n = sc.nextInt();

        if (n >= 1 && n <= 26) {
            System.out.println((char)('A' + n - 1));
        } else {
            System.out.println("Invalid position");
        }
    }
}
