import java.util.*;
class Str_len{
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner as= new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = as.nextLine();
        int len=0;
        for(@SuppressWarnings("unused") char c:s.toCharArray()){
            len++;
        }
        System.out.println(len);
    
    }
}