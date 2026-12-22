public class UppercaseWithNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 26; i++) {
            System.out.println(i + " - " + (char)('A' + i - 1));
        }
    }
}
