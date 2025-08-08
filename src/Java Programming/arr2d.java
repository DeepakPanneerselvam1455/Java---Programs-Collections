import java.util.Scanner;

public class arr2d {
    public static void main(String[] args) {
        Scanner as = new Scanner(System.in);
        System.out.println("Enter a row: ");
        int n = as.nextInt();
        System.out.println("Enter a col: ");
        int m = as.nextInt();
        int[][] a = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = as.nextInt();
            }
        }
        as.close(); // Close the scanner to avoid resource leak

        // Uncomment below to print column sums
        // int sum = 0;
        // for (int j = 0; j < m; j++) {
        //     for (int i = 0; i < n; i++) {
        //         sum += a[i][j];
        //     }
        //     System.out.println(sum);
        //     sum = 0;
        // }

        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == j) sum += a[i][j];
            }
        }
        System.out.println(sum);
    }

}
