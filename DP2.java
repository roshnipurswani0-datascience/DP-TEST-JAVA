
public class DP2 {
    public static void main(String[] args) {

        int n = 6;
        int[] blocked = {2, 5};
        long[] dp = new long[n + 1];
        boolean[] isBlocked = new boolean[n + 1];

        for (int i = 0; i < blocked.length; i++) {
            isBlocked[blocked[i]] = true;
        }
        if (isBlocked[n]) {
            System.out.println(0);
            return;
        }
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            if (isBlocked[i]) {
                dp[i] = 0;
            }
            else {

                if (i >= 1) {
                    dp[i] += dp[i - 1];
                }

                if (i >= 2) {
                    dp[i] += dp[i - 2];
                }

                if (i >= 3) {
                    dp[i] += dp[i - 3];
                }

                dp[i] = dp[i] % 1000000007;
            }
        }

        System.out.println(dp[n]);
    }
}

