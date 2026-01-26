import java.util.*;
class harry
{
  public static void main(String[] args) {
      Scanner sc = new Scanner (System.in);
      System.out.println("enter the current year and birth year");
      int current = sc.nextInt();
      int birth = sc.nextInt();
      int age = current-birth;
      System.out.println("The age of harry:"+age);
  }
}