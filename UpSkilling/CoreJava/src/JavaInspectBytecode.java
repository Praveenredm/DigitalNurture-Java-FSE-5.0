public class JavaInspectBytecode{

    public void show(){
        int a=10;
        int b=20;
        int c=a+b;
        System.out.println(c);
    }
    public static void main(String[] args){
        JavaInspectBytecode d=new JavaInspectBytecode();
        d.show();
    }
}