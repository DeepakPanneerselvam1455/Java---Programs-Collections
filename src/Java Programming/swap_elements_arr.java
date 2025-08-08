import java.util.*;
class swap_elements_arr{
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner as = new Scanner(System.in);
        int n= as. nextInt();
        int[] a= new int[n];
        for(int i=0; i<n; i++) a[i]=as.nextInt();
        int p1= as.nextInt();
        int p2= as.nextInt();
        int temp=0;
        if(p1<0 || p2<0 || p1>n || p2>n){
            System.out.println("Invaild");
            return;
        }
            temp=a[p1];
            a[p1]=a[p2];
            a[p2]=temp;
        for(int i:a) System.out.print(i+" ");
    }
}