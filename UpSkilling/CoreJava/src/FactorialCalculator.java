import java.util.Scanner;
public class FactorialCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int fact =1;
        if(num>0){
        for(int i=1;i<=num;i++){
            fact = fact*i;
        }}
        else{
            System.out.println("Enter the positive number");
        }
        System.out.println("Factorial of the given number " + fact);

    }
}
