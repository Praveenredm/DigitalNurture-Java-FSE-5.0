import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number from 1 - 10");

        if(sc.hasNextInt()){
            int num = sc.nextInt();

            for(int i=1;i<=10;i++){
                System.out.println(num + "*" + i + "=" + num*i);
            }
        }
        else{
            System.out.println("Enter a Valid Number from 1 - 10");
        }
    }
}
