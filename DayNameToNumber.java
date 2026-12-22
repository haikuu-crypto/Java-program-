import java.util.Scanner;

public class DayNameToNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weekday name: ");
        String day = sc.nextLine().trim().toLowerCase();

        switch (day) {
            case "monday": System.out.println(1); break;
            case "tuesday": System.out.println(2); break;
            case "wednesday": System.out.println(3); break;
            case "thursday": System.out.println(4); break;
            case "friday": System.out.println(5); break;
            case "saturday": System.out.println(6); break;
            case "sunday": System.out.println(7); break;
            default: System.out.println("Invalid weekday");
        }
    }
}
