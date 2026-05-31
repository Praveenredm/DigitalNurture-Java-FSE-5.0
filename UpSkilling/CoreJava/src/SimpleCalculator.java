import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1");
        double num1 = sc.nextDouble();
        System.out.println("Enter the number 2");
        double num2 = sc.nextDouble();

        System.out.println("Enter the Operation (+, -, *, /): ");
        char ch = sc.next().charAt(0);
        switch(ch){
            case '+':
                System.out.println("Result =" + (num1+num2));
                break;
            case '-':
                System.out.println("Result =" + (num1-num2));
                break;
            case '*':
                System.out.println("Result =" + (num1*num2));
                break;
            case '/':
                if(num2 == 0){
                    System.out.println("Error: Divission by zero is not allowed: ");
                }else {
                    System.out.println("Result =" + (num1 / num2));
                }
                break;

            default:
                System.out.println("Invalid operation, Please use (+, -, *, /)");
        }
          sc.close();
    }
}
