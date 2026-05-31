import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
public class FileWriting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String");
        String input = sc.nextLine();

        try {
            FileWriter writer = new FileWriter("Output1.txt");
            writer.write(input);
            writer.close();
        }
        catch(IOException e){
            System.out.println("Error writting to file");
        }
    }
}
