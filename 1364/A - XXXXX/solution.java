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
    int x = sc.nextInt();
 
    int nums[] = new int[n];
 
    for(int i = 0 ; i<n ; i++) {
      nums[i] = sc.nextInt();
    }
 
    int totalSum = 0;
    int prefixSum[] = new int[n];
    int maxLength = -1;
 
    prefixSum[0] = nums[0];
    totalSum += nums[0];
 
    for(int i = 1 ; i<n ; i++) {
      prefixSum[i] = prefixSum[i-1] + nums[i];
      totalSum += nums[i];
    }
 
    for(int i = 0 ; i<n ; i++) {
      int firstHalf = prefixSum[i];
      int secondHalf = totalSum - prefixSum[i] + nums[i];
 
      if(firstHalf%x != 0) {
        maxLength = Math.max(maxLength , i+1);
      }
      if(secondHalf%x != 0) {
        maxLength = Math.max(maxLength , n-i);
      }
    }
 
    System.out.println(maxLength);
  }
 
}