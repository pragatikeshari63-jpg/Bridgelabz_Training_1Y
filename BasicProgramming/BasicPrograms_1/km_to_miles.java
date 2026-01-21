import java.util.*;
class km_to_miles
{
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the km");
      int km = sc.nextInt();
      double miles = km/1.6;
      System.out.println("The no. of miles is:"+miles);
  }
}