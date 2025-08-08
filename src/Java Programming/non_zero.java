public class non_zero {
    public static void main(String[] args) {
        int a[] = {1, 0, 2, 0, 3, 0};
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) System.out.print(a[i] + " ");
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] == 0) System.out.print(a[i] + " ");
        }
    }
}
