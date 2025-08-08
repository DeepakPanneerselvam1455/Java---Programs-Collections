public class add_digits {
    public static void main(String[] args) {
        int num = 547698;
        int sum = 0,rev=0,temp=0;
        while (num != 0) {
            int digit = num % 10;
            sum += digit;
            rev=rev*10 + digit;
            num /= 10;
        }
        while(rev!=0){
            int digit = temp % 10;
            rev =rev*10 + digit;
            rev /= 10;
        }
        int ans= sum*rev;
        if(ans==num) System.out.print("Magic no");
        else System.out.print("No a Magic No");
    }
}
