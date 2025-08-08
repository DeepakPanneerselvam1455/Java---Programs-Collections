import java.util.Scanner;

public class arr_mul {
    public static void main(String[] args) {
        Scanner as = new Scanner(System.in);
        int n = as.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = as.nextInt();
        as.close(); // Close the scanner to avoid resource leak

        if (n == 1) {
            System.out.print(a[0]);
            return;
        }

        int[] res = new int[n];
        res[0] = a[1];
        res[n - 1] = a[n - 2];
        for (int i = 1; i < n - 1; i++) {
            res[i] = a[i - 1] * a[i + 1];
        }
        for (int i : res) System.out.print(i + " ");
    }
}
