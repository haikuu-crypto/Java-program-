import java.util.Scanner;

public class RemainingDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday",
                         "Friday", "Saturday", "Sunday"};

        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        if (day < 1 || day > 7) {
            System.out.println("Invalid day number");
        } else {
            for (int i = day; i < 7; i++) {
                System.out.println(days[i]);
            }
        }
    }
}
