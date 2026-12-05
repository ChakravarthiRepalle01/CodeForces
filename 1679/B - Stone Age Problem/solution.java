import java.util.Scanner;
import java.util.Arrays;
 
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
 
    int n = sc.nextInt();
    int q = sc.nextInt();
 
    int nums[] = new int[n];
 
    long totalSum = 0;
 
    for(int i = 0 ; i<n ; i++) {
      nums[i] = sc.nextInt();
      totalSum += nums[i];
    }
 
    int lastModified[] = new int[n];
    int lastX = 0;
    int lastXTimeStamp = -2;
 
    Arrays.fill(lastModified , -1);
 
    for(int i = 0 ; i<q ; i++) {
      int t = sc.nextInt();
 
      if(t == 1) {
        int idx = (sc.nextInt()-1);
        int x = sc.nextInt();
 
        if(lastModified[idx] < lastXTimeStamp) {
          nums[idx] = lastX;
          totalSum = totalSum - nums[idx] + x;
          nums[idx] = x;
        }
        else {
          totalSum = totalSum - nums[idx] + x;
          nums[idx] = x;
        }
        lastModified[idx] = i;
      }
      else {
        int x = sc.nextInt();
        totalSum = 1L*n*x;
        lastX = x;
        lastXTimeStamp = i;
      }
 
      System.out.println(totalSum);
    }
 
    sc.close();
  }
}