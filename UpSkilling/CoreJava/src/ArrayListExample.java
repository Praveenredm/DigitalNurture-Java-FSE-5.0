import java.util.*;
public class ArrayListExample {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of Students");
        int N = sc.nextInt();
        sc.nextLine();
        java.util.ArrayList<String> li = new java.util.ArrayList<>();
        for(int i=0;i<N;i++){
            String s = sc.nextLine();
            li.add(s);
        }
        System.out.println("Student List " + li);
    }
}
