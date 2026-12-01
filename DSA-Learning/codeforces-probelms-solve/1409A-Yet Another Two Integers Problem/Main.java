import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt();
        while (t-- > 0) {
            int a = scan.nextInt();
            int b = scan.nextInt();
            int diff = Math.abs(a - b);
            int ans = diff / 10;
            ans = (diff % 10 > 0) ? ans + 1 : ans;
            System.out.println(ans);
        }
    }
}