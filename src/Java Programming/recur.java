public class recur {
    public static void m1(int n){
        if(n==0) return;
        m2(n-1);
    }
    public static void m2(int n){
        m1(n);
        System.out.print(n+" ");
        m1(n);
        System.out.println(n);
    }
    public static void main(String[] args) {
        m1(5);
    }
    
}
