import java.util.*;
class celsius_to_fahrenheit
{
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the temp in celsius");
      int c=sc.nextInt();
      double f=(c*9/5)+32;
      System.out.println("The fahrenheit value:"+f);
  }
}