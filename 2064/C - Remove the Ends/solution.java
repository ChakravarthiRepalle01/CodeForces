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
 
        int a[] = new int[n];
 
        for(int i = 0 ; i<n ; i++) a[i] = in.nextInt();
 
        long[] prefPos = new long[n + 1];
 
        for (int i = 1; i <= n; i++) {
            prefPos[i] = prefPos[i - 1] + (a[i - 1] > 0 ? a[i - 1] : 0);
        }
 
        long[] suffNeg = new long[n + 2];
        for (int i = n; i >= 1; i--) {
            suffNeg[i] = suffNeg[i + 1] + (a[i - 1] < 0 ? -a[i - 1] : 0);
        }
 
        long ans = 0;
        for (int k = 0; k <= n; k++) {
            ans = Math.max(ans, prefPos[k] + suffNeg[k + 1]);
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