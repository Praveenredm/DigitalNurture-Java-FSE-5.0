public class Typecasting {
    public static void main(String[] args){
        double salary = 56000.00;
        int age = 21;

        int salary1 = (int) salary;
        System.out.println("Double to Int " + salary1);

        double age1 = (double) age;
        System.out.println("Int to Double " + age1);
    }
}
