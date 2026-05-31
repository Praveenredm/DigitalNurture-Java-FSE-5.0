import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class ReflectionDemo {

    // Added the greet method inside this class so it can be successfully invoked below
    public void greet(String name) {
        System.out.println("Hello, " + name + "! Welcome to Reflection.");
    }

    public static void main(String[] args) {
        try {
            // FIXED: Removed "exercise.src." package prefix to match IntelliJ's output directory
            Class<?> cls = Class.forName("ReflectionDemo");
            System.out.println("Class Name: " + cls.getName());

            Method[] methods = cls.getDeclaredMethods();
            System.out.println("\nMethods in Class:");

            for (Method m : methods) {
                System.out.print("Method: " + m.getName());

                Parameter[] params = m.getParameters();
                System.out.print(" (");

                for (int i = 0; i < params.length; i++) {
                    System.out.print(params[i].getType().getSimpleName() + " " + params[i].getName());
                    if (i < params.length - 1)
                        System.out.print(", ");
                }
                System.out.println(")");
            }

            Object obj = cls.getDeclaredConstructor().newInstance();
            Method greetMethod = cls.getMethod("greet", String.class);
            System.out.println("\nInvoking Method:");
            greetMethod.invoke(obj, "Praveen");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
