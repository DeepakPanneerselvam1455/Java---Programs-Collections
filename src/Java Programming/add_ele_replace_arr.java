import java.util.Scanner;

public class add_ele_replace_arr {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner as = new Scanner(System.in);
        int n= as. nextInt();
        int[] a= new int[n];
        for(int i=0; i<n; i++) a[i]=as.nextInt();
        replace_ele(n, a);
        for(int i:a) System.out.print(i+" ");
        as.close();
    }
    
    public static int[] replace_ele(int n, int[] a)
    {
        for(int i=0; i<n; i++){
            int sum=0;
            for(int j=i+1;j<n;j++){
                sum+=a[j];
            }
            a[i]=sum;
        }
        return a;
    }
}
