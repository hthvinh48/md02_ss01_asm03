import java.util.Scanner;

public class Ss01Asm03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tử 1 (a): ");
        int a = Integer.parseInt(sc.nextLine());
        System.out.print("Mẫu 1 (b): ");
        int b = Integer.parseInt(sc.nextLine());
        System.out.print("Tử 2 (c): ");
        int c = Integer.parseInt(sc.nextLine());
        System.out.print("Mẫu 2 (d): ");
        int d = Integer.parseInt(sc.nextLine());
        sc.close();

        if (b == 0 || d == 0) {
            System.out.println("Mẫu số phải khác 0!");
            return;
        }

        int resultAbove = a * d + b * c;
        int resultBelow = b * d;

        int gcd =  gcd(resultAbove, resultBelow);

        resultAbove = resultAbove / gcd;
        resultBelow = resultBelow / gcd;

        System.out.println("Kết quả: " + resultAbove + "/"  + resultBelow);
    }

    public static int gcd (int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        if (b == 0)
            return a;
        else
            return gcd(b, a % b);
    }
}
