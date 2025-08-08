public class greatest_Prime_number {
    public static void main(String[] args) {
        int n = 1000;
        int max = 0;
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                }
                if (isPrime) {
                    max = Math.max(max, i);
                }
            }
        }
        System.out.println(max);
    }
}
