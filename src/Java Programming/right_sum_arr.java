import java.util.Scanner;

class right_sum_arr{
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner as = new Scanner(System.in);
        int n= as. nextInt();
        int[] a= new int[n];
        for(int i=0; i<n; i++) a[i]=as.nextInt();
        right_sum(n, a);
        for(int i:a) System.out.print(i+" ");
    }
    public static int[] right_sum(int n, int[] a){
        int sum=0;
        for(int i=0; i<n; i++){
            sum=sum+a[i];
            a[i]= sum;
        }
        return a;
    }
}
/*
5
1 2 3 4 5 

0 1 3 6 10 
1 3 6 10 15------------------------------ 
*/ 