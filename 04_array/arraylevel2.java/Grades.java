import java.util.Scanner;

class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] m = new int[n];
        double[] p = new double[n];
        char[] g = new char[n];

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
            if (a < 0 || b < 0 || c < 0) i--;
            else {
                m[i] = a + b + c;
                p[i] = m[i] / 3.0;
                g[i] = p[i] >= 80 ? 'A' : p[i] >= 70 ? 'B' : p[i] >= 60 ? 'C' : p[i] >= 50 ? 'D' : p[i] >= 40 ? 'E' : 'R';
                System.out.println(p[i] + " " + g[i]);
            }
        }
    }
}

