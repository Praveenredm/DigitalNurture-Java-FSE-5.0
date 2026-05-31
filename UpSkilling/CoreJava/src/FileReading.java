import java.util.Scanner;
import java.io.IOException;
import java.io.File;
public class FileReading {
    public static void main(String[] args){

        try{
            File file = new File("Output1.txt");
            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){
                String s = sc.nextLine();
                System.out.println(s);
            }
        }
        catch(IOException e){
            System.out.println("File not found");
        }
    }
}
