class chack_rep{
    public static void main(String[] args) {
        int a1[] = {1, 1, 2, 2, 3, 3};
        int n = a1.length;
        // Print only unique elements (remove duplicates)
        System.out.print("Unique elements: ");
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < i; j++) {
                if (a1[i] == a1[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                System.out.print(a1[i] + " ");
            }
        }
    }
}