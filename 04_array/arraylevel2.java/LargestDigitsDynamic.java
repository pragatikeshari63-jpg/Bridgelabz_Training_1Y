import java.util.Scanner;

class LargestDigitsDynamic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), size = 10, idx = 0;
        int[] arr = new int[size];
        while (n > 0) {
            if (idx == size) {
                int[] t = new int[size * 2];
                for (int i = 0; i < size; i++) t[i] = arr[i];
                arr = t;
                size *= 2;
            }
            arr[idx++] = n % 10;
            n /= 10;
        }
        int max = 0, second = 0;
        for (int i = 0; i < idx; i++) {
            if (arr[i] > max) {
                second = max;
                max = arr[i];
            } else if (arr[i] > second && arr[i] != max) second = arr[i];
        }
        System.out.println(max);
        System.out.println(second);
    }
}
