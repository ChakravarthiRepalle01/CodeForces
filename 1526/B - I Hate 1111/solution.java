import java.util.Scanner;
 
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
 
    int t = sc.nextInt();
 
    while(t > 0) {
      solve(sc);
      t--;
    }
 
    sc.close();
  }
 
  public static void solve(Scanner sc) {
    int n = sc.nextInt();
 
    int coeff1 = n/11;
    int coeff2 = n%11;
 
    int x = coeff1 - 10*coeff2;
    int y = coeff2;
 
    if(x>=0 && y>=0 && (n == (11*x + 111*y))) {
      System.out.println("YES");
    }
    else {
      System.out.println("NO");
    }
  }
 
}