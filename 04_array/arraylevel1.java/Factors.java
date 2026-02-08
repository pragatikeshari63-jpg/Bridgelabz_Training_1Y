import java.util.Scanner;

class Factors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), size = 10, idx = 0;
        int[] f = new int[size];
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                if (idx == size) {
                    int[] t = new int[size * 2];
                    for (int j = 0; j < size; j++) t[j] = f[j];
                    f = t;
                    size *= 2;
                }
                f[idx++] = i;
            }
        }
        for (int i = 0; i < idx; i++) System.out.print(f[i] + " ");
    }
}
