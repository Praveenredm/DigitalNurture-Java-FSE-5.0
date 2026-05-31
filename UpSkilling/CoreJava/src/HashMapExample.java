import java.util.*;
public class HashMapExample {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Student");
        int a = sc.nextInt();
        java.util.HashMap<Integer,String> hp = new java.util.HashMap<>();
        for(int i=0;i<a;i++){
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            hp.put(id,name);
        }
        System.out.println("Enter the Student ID");
        int enter = sc.nextInt();
        if(hp.containsKey(enter)){
            System.out.println("Student Name " +hp.get(enter));
        }else{
            System.out.println("Student ID not found");
        }

    }
}
