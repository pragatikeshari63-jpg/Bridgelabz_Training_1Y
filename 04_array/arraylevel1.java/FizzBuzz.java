import java.util.Scanner;

class FizzBuzz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) return;
        String[] arr = new String[n + 1];
        for (int i = 0; i <= n; i++) {
            if (i % 15 == 0 && i != 0) 
            arr[i] = "FizzBuzz";
            else if (i % 3 == 0 && i != 0) 
            arr[i] = "Fizz";
            else if (i % 5 == 0 && i != 0)
             arr[i] = "Buzz";
            else arr[i] = String.valueOf(i);
        }
        for (int i = 0; i <= n; i++)
            System.out.println("Position " + i + " = " + arr[i]);
    }
}
