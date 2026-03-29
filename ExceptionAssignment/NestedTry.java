package ExceptionAssignment;
import java.util.*;

public class NestedTry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int arr[] = {10, 20, 30, 40};
            System.out.print("Enter index: ");
            int index = sc.nextInt();
            try {
                System.out.print("Enter divisor: ");
                int d = sc.nextInt();
                int result = arr[index] / d;
                System.out.println("Result: " + result);
            }
            catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero!");
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        }
    }
}

