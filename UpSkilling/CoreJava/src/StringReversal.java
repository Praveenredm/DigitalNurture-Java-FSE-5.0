import java.util.Scanner;
public class StringReversal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
       String input = sc.nextLine();

       StringBuilder sb = new StringBuilder(input);
        System.out.println("Reversed String " + sb.reverse());
    }
}
