import java.util.Scanner;
public class NumberFormat {
    public static void generateException(String text) {
        int num = Integer.parseInt(text);
        System.out.println(num);
    }
    public static void handleException(String text) {
        try {
            int num = Integer.parseInt(text);
            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        generateException(text);
    }
}
