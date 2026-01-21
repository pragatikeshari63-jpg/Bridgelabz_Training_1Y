import java.util.*;
class Volume_of_cylinder
{
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the height and radius");
      int h =sc.nextInt();
      int r =sc.nextInt();
      double vol = 3.14*r*r*h;
      System.out.println("The volume of cylinder:"+vol);
  }
}