import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Marks out of 100");

        if(sc.hasNextInt()){
            int marks = sc.nextInt();
            if(marks>=90 && marks<=100){
                System.out.println("A");
            }
            else if(marks>=80 && marks<=89){
                System.out.println("B");
            }
            else if(marks>=70 && marks<=79){
                System.out.println("C");
            }
            else if(marks>=60 && marks<=69){
                System.out.println("D");
            }
            else{
                System.out.println("F");
            }
        }
        else{
            System.out.println("Enter the Valid Grade out of 100");
        }
    }
}
