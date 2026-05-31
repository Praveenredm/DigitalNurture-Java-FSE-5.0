public class MethodOverloading {
    static int add(int a , int b){
        return a+b;
    }
    static double add(double a, double b)
    {
        return a+b;
    }
    static int add(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String[] args){
        int num1 = add(12,23);
        double num2 = add(12.5,123.4);
        int num3 = add(4,8,5);
        System.out.println(num1+" "+ num2 + " " + num3);
    }
}
