import java.util.*;
class nonrep{
    public static void main(String[] args) {
        Scanner as = new Scanner(System.in);
        int n = as.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = as.nextInt();
        }
        as.close(); // Close the scanner to avoid resource leak
        dig(a);
    }

    public static void dig(int[] a){
        int n= a.length;
        a[n-1]=a[n-1]+1;
        for(int i:a) System.out.print(i+" ");
    }
}