import java.util.Scanner;
public class PalindromeChecker {
    public static void main(String[] arggs){
        Scanner sc= new Scanner(System.in);
        String input = sc.nextLine();
        String input1 = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        StringBuilder sb = new StringBuilder(input1);
        String reversed = sb.reverse().toString();
        if(input1.equals(reversed)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
