import java.util.Scanner;

public class SmallestOfFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 5 numbers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        int n4 = sc.nextInt();
        int n5 = sc.nextInt();
        int result = ((((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) < n5 ? (((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) : n5);
        System.out.println("Smallest number: " + result);
    }
}
