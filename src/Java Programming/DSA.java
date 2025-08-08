import java.util.*;
class DSA{
    public static void main(String[] aaa) {
        Scanner as = new Scanner(System.in);
        int p = as.nextInt();
        int q = as.nextInt();
        int m = as.nextInt();
        as.close(); // Close the scanner to avoid resource leak
        int n = p * q;
        int on = (p - 1) * (q - 1);
        int e = 0, d = 0;

        // Find e such that 1 < e < on and gcd(e, on) == 1
        for (int i = 2; i < on; i++) {
            if (gcd(i, on) == 1) {
                e = i;
                break;
            }
        }

        // Find d such that (d * e) % on == 1
        for (int i = 2; i < on; i++) {
            if ((i * e) % on == 1) {
                d = i;
                break;
            }
        }

        System.out.println("e: " + e + " on: " + on + " d: " + d + " m: " + m + " n: " + n);
        int c = (int) (Math.pow(m, e) % n);
        System.out.println("Encrypted: " + c);
        int decrypted = (int) (Math.pow(c, d) % n);
        System.out.println("Decrypted: " + decrypted);
    }

    // Helper function to compute gcd
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

}