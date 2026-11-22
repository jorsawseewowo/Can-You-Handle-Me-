import java.util.Scanner;

public class activity1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter two numbers:");
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = x / y;
            System.out.println(x + " / " + y + " = " + z);
        } catch (ArithmeticException ex) {
            System.out.println("--- catch block ---");
            System.out.println(ex.toString());
        } finally {
            System.out.println("--- finally block ---");
            System.out.println("App designed by");
            System.out.println("Corps");
            sc.close();
        }
    }
}