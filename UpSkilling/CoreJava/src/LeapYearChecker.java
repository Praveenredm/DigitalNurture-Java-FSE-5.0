import java.util.Scanner;
public class LeapYearChecker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Year");

        if(sc.hasNextInt()){
            int num = sc.nextInt();

            if(num % 4 == 0 && num % 100 !=0  || num%400 == 0){
                System.out.println(num + " is a Leap Year");
            }
            else{
                System.out.println(num + " is not a leap year");
            }
        }
        else{
            System.out.println("Invalid input. Please enter a valid year.");
        }
        sc.close();
    }
}
