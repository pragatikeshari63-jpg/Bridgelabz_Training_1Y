import java.util.Scanner;

class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), c = 0;
        int temp = n;
        while (temp > 0) {
            c++;
            temp /= 10;
        }
        int[] arr = new int[c];
        for (int i = 0; i < c; i++) {
            arr[i] = n % 10;
            n /= 10;
        }
        for (int i = 0; i < c; i++) System.out.print(arr[i]);
    }
}
