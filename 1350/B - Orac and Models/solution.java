// _________ .__            __                                       __  .__    .__ 
// \_   ___ \|  |__ _____  |  | ______________ ___  _______ ________/  |_|  |__ |__|
// /    \  \/|  |  \\__  \ |  |/ /\_  __ \__  \\  \/ /\__  \\_  __ \   __\  |  \|  |
// \     \___|   Y  \/ __ \|    <  |  | \// __ \\   /  / __ \|  | \/|  | |   Y  \  |
//  \______  /___|  (____  /__|_ \ |__|  (____  /\_/  (____  /__|   |__| |___|  /__|
//         \/     \/     \/     \/            \/           \/                 \/    
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        FastScanner in = new FastScanner();
        PrintWriter out = new PrintWriter(System.out);
 
        int t = 1;
        t = in.nextInt();
        while (t > 0) {
            solve(in, out);
            t--;
        }
 
        out.flush();
    }
 
    public static void solve(FastScanner in, PrintWriter out) {
        int n = in.nextInt();
 
        int nums[] = new int[n+1];
 
        for(int i = 1 ; i<=n ; i++) {
            nums[i] = in.nextInt();
        }
 
        int ans = 0;
 
        int dp[] = new int[n+1];
 
        for(int i = 1 ; i<=n ; i++) {
            dp[i] = 1;
 
            for(int d = 1 ; d*d<=i ; d++) {
                if(i%d == 0) {
                    int div1 = d;
                    int div2 = i/d;
 
                    if(div1 < i && nums[div1] < nums[i]) {
                        dp[i] = Math.max(dp[i] , dp[div1] + 1);
                    }
                    
                    if(div2 < i && div1!=div2 && nums[div2] < nums[i]) {
                        dp[i] = Math.max(dp[i] , dp[div2] + 1);
                    }
                }
            }
 
            ans = Math.max(ans , dp[i]);
        }
 
        out.println(ans);
    }
 
    public static long getGcd(long a , long b) {
        if(b == 0) return a;
        return getGcd(b, a%b);
    }
 
    public static int getGcd(int a , int b) {
        if(b == 0) return a;
        return getGcd(b, a%b);
    }
 
    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
 
        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }
 
        int nextInt() { 
            return Integer.parseInt(next());
        }
 
        long nextLong() {
            return Long.parseLong(next());
        }
    }
}