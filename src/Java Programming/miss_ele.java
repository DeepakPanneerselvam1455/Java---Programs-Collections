import java.util.Arrays;

public class miss_ele {
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        int a[]={4,6,7,9};
        Arrays.sort(a);
        int pos=a[0];
        for(int i=0;i<a.length; i++){
            if(a[i]!=pos){
                System.out.print(pos+" ");
                pos++;
            }
            pos++;
        }
        System.out.println();

        for(int i=0; i<a.length-1; i++){
            int sum=0;
            for(int j=i+1; j<a.length; i++){
                sum=a[i]+a[j];
                break;
            }
            if(sum%2==0) System.out.print((sum/2)+" ");
        }

        System.out.println();

        for(int i=0; i<a.length-1; i++){
            if((a[i]+1)!=a[i]) System.out.print((a[i]+1)+" ");
        }
    }
}
