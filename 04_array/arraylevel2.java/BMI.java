import java.util.Scanner;

class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] h = new double[n];
        double[] w = new double[n];
        double[] bmi = new double[n];

        for (int i = 0; i < n; i++) {
            h[i] = sc.nextDouble();
            w[i] = sc.nextDouble();
            bmi[i] = w[i] / (h[i] * h[i]);
            if (bmi[i] < 18.5) System.out.println("Underweight");
            else if (bmi[i] < 25) System.out.println("Normal");
            else if (bmi[i] < 40) System.out.println("Overweight");
            else System.out.println("Obese");
        }
    }
}

