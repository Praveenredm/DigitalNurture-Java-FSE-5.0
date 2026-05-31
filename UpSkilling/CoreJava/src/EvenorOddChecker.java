import java.util.Scanner;
public class EvenorOddChecker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an Integer");

        if(sc.hasNextInt()) {
                  int num = sc.nextInt();
            if (num % 2 == 0) {
                System.out.println(num + " is Even");
            } else {
                System.out.println(num + " is Odd");
            }
        }
        else{
            System.out.println("Enter the valid Integer");
        }
    }
}
