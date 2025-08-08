class Main {
    public static void main(String[] args) {
        int n=6935;
        int diff=0;
        int pv =1;
        int res=0;
        while(n>100){
        res=dic(n,diff,pv);
        n=res;
       }
       System.out.println(res); 
        
        // while(n/pv>10){
        //     pv*=10;
        // }
        // int i=1;
        // while(n>0){
        //     int fd=n/pv;
        //     n=n%pv;
        //     int ld=n%10;
        //     n/=10;
        //     pv=pv/100;
        //     System.out.println(fd+" "+ld);
        //     int sum=Math.abs(fd-ld);
        //     //System.out.println(pv);
        //     if(sum>diff) diff=sum;
        // }
        // System.out.println(diff);
    }
        public static int dic(int n, int diff, int pv){
            int r=0;
        while(n>10){
            int ld1= n%10;
            n/=10;
            int ld2= n%10;
            diff=Math.abs(ld1-ld2);
            r=r+(pv*diff);
            pv=pv*10;
        }
        return r;
    }
}