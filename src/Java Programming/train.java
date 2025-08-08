

public class train {
    public static void main(String[] args) {
        // Arrival and departure times of trains
        double[] a = {7.00, 7.30, 8.00, 8.45, 9.00};
        double[] d = {7.25, 8.00, 8.25, 9.00, 9.15};

        // Find minimum number of platforms required
        int n = a.length;
        int platforms = 1, maxPlatforms = 1;
        int i = 1, j = 0;

        // Sort arrival and departure times if not already sorted
        // Arrays.sort(a);
        // Arrays.sort(d);

        while (i < n && j < n) {
            if (a[i] <= d[j]) {
                platforms++;
                if (platforms > maxPlatforms)
                    maxPlatforms = platforms;
                i++;
            } else {
                platforms--;
                j++;
            }
        }

        System.out.println("Minimum number of platforms required: " + maxPlatforms);
    }
}
