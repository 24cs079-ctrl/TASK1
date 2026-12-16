import java.util.Scanner;

public class TempleStaircase {
    public static int countLamps(int n) {
        if (n <= 1) {
            return 1;
        }
        return n + countLamps(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            System.out.println(countLamps(n));
        }
        sc.close();
    }
}
