import java.util.Scanner;
 
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
 
    int n = sc.nextInt();
    int m = sc.nextInt();
 
    System.out.println(Math.min(n , Math.min(m , (n+m)/3)));
 
    sc.close();
  }
}