import java.util.Scanner;

public class Armstrong_number {
    public static void main(String[] args) {
        Scanner as= new Scanner(System.in);
        int n = as.nextInt();
        int sum = 0;
        int temp = n;
        int len = String.valueOf(n).length();
        while (temp != 0) {
            int rem = temp % 10;
            sum = sum + (int) Math.pow(rem,len); 
            temp/=10;
        }
        if (n == sum) System.out.println(n + " is an Armstrong number");
        else System.out.println(n + " is not an Armstrong number");   
        as.close(); 
    }
}
