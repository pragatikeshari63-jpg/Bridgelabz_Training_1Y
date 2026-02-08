import java.util.Scanner;

class SumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[10];
        int i = 0;
        while (true) {
            double n = sc.nextDouble();
            if (n <= 0 || i == 10) break;
            arr[i++] = n;
        }
        double sum = 0;
        for (int j = 0; j < i; j++) sum += arr[j];
        System.out.println(sum);
    }
}
