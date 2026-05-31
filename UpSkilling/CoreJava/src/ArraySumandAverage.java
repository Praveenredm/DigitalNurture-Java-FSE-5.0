import java.util.Scanner;
public class ArraySumandAverage {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num <=0){
            System.out.println("Invalid input");
        }
        int[] arr = new int[num];
        int sum =0;

        System.out.println("Enter element");
        for(int i=0;i<num;i++){
            arr[i] = sc.nextInt();
            sum =sum+arr[i];
        }

        double average = (double)sum/num;
        System.out.println("sum "+ sum);
        System.out.println("Average " + average);
    }
}
