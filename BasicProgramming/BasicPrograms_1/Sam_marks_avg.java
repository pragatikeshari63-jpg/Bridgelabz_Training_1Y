import java.util.*;
class Sam_marks_avg
{
  public static void main(String[] args) {
      Scanner sc = new Scanner (System.in);
      System.out.println("Enter the marks of three subjects");
      int phys=sc.nextInt();
      int chem = sc.nextInt();
      int maths=sc.nextInt();
      double avg = (phys+chem+maths)/3;
      System.out.println("Avg is:"+avg);

  }
}