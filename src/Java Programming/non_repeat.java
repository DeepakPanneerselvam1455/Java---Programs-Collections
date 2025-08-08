public class non_repeat {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3};
        int u = 0;
        for (int i = 0; i < a.length; i++) {
            u = u ^ a[i];
        }
        System.out.println("Non-repeating element: " + u);
    }
}
