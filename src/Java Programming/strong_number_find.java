import java.util.Scanner;

public class strong_number_find{
    public static void main(String[] args) {
        Scanner as= new Scanner(System.in);
        int n = as.nextInt();
        int sum = 0;
        int fact =1;
        int temp = n;
        while(n!=0){
            int rem = n%10;
            for(int i=1; i<=rem; i++){
                fact*=i;
            }
            sum=sum+fact;
            fact=1;
            n=n/10;

        }
        if(temp == sum) System.out.println("strong number");
        else System.out.println(" not a strong number");
        as.close();
    }
    
}