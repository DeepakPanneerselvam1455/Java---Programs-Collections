import java.util.*;
public class merge2arr {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner as= new Scanner(System.in);
        int a= 3;
        int b= 4;
        int c= a+b;
        int[] arr1 =  new int [a];
        int[] arr2 =  new int [b];
        int[] arr3 =  new int [c];
        for(int i=0; i<3; i++) arr1[i]=as.nextInt();
        for(int i=0; i<4; i++) arr2[i]=as.nextInt();
        for(int i=0; i<c; i++){
            if(i<a) arr3[i]=arr1[i];
            else arr3[i] = arr2[i-a];
        }
        for(int i=0; i<c; i++) System.out.print(arr3[i]+" ");
    }
}
