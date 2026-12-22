import java.util.Scanner;

public class SmallestOfSeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 7 numbers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        int n4 = sc.nextInt();
        int n5 = sc.nextInt();
        int n6 = sc.nextInt();
        int n7 = sc.nextInt();
        int result = ((((((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) < n5 ? (((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) : n5) < n6 ? ((((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) < n5 ? (((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) : n5) : n6) < n7 ? (((((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) < n5 ? (((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) : n5) < n6 ? ((((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) < n5 ? (((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) < n4 ? ((n1 < n2 ? n1 : n2) < n3 ? (n1 < n2 ? n1 : n2) : n3) : n4) : n5) : n6) : n7);
        System.out.println("Smallest number: " + result);
    }
}
