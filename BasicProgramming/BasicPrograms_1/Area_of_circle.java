import java.util.*;
class Area_of_circle
{
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the radius");
      int r =sc.nextInt();
      double area = 3.14*r*r;
      System.out.println("Area of circle:"+area);
  }
}