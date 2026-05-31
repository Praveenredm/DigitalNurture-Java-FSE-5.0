import java.io.*;
import java.net.*;

public class Client{
    public static void main(String[] args){
        try(Socket s=new Socket("localhost", 5000);
            BufferedReader br=new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter pw=new PrintWriter(s.getOutputStream(), true)){
            pw.println("Hello Server");
            String msg=br.readLine();
            System.out.println("Server: " + msg);
        }catch(java.net.ConnectException e){
            System.out.println("Unable to connect to server on localhost:5000");
        }catch(java.io.IOException e){
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}