// import java.util.*;

// public class Painter {
//     public static void main(String[] args) {
//         int a=2;
//         int b=1;
//         int arr[]= {10,20,30,40};
//         int c=0;

//         for(int i: arr) c+=i;
//         int l=0, h=c,sum=0;
//         int mid,i=0;


//         while(l>h){
//             mid= (l+h)/2;
//             sum+=arr[i];
//             if(sum<mid){
//                 h= mid+1;
//             }
//             if(sum>mid){
//                 l=mid+1;
//             }
//             if(sum==mid){
//                 int tem= l;
//                 l=h;
//                 h=tem;
//             }
//             System.out.println(l+" "+h+" "+mid+" "+sum);
//         }
//         System.out.println(b*h);
//     }
// }

public class Painter {    public static void main(String[] args) {
        int a = 2;  // Number of painters
        int b = 1;  // Time per unit
        int arr[] = {10, 20, 30, 40}; // Board sizes
        int l = 0, h = 0;
        for (int i : arr) {
            h += i;
        }
        int mid, result = -1;
        while (l <= h) {
            mid = (l + h) / 2;
            if (isValid(arr, a, mid)) {
                result = mid;
                h = mid - 1;
            } 
            else {
                l = mid + 1;   
            }
        }
        System.out.println(b * result);
    }
    public static boolean isValid(int [] arr, int a, int mid){
        int painter = 1;
        int c = 0;
        for(int i=0; i<arr.length; i++){
            c += arr[i];
            if(c <= mid){
                continue;
            }
            else{
                painter++;
                if(painter > a) return false;
                c = arr[i];
            }  
        }
        return true;
    }
}











































// public class Painter {
//     public static void main(String[] args) {
//         int a = 2;
//         int b = 1;
//         int arr[] = {10, 20, 30, 40};

//         int c = 0, maxElement = arr[0];
//         for (int i = 0; i < arr.length; i++) {
//             c += arr[i];
//             if (arr[i] > maxElement) {
//                 maxElement = arr[i];
//             }
//         }

//         int l = maxElement;
//         int h = c;
//         int mid, sum, painters;

//         while (l <= h) {
//             mid = (l + h) / 2;
//             sum = 0;
//             painters = 1;

//             for (int i = 0; i < arr.length; i++) {
//                 if (sum + arr[i] > mid) {
//                     painters++;
//                     sum = arr[i];
//                 } else {
//                     sum += arr[i];
//                 }
//             }

//             if (painters <= a) {
//                 h = mid - 1;
//             } else {
//                 l = mid + 1;
//             }
//         }

//         System.out.println(b * l);
//     }
// }
