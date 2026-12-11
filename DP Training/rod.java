

public class rod {
    public static void main(String[] args) {
        
        int[][] dp = new int[m + 2][m + 2];

// Think about the order of these loops

for (...) {  // interval length

    for (...) {  // starting index

        int j = ...; // ending index

        dp[i][j] = Integer.MAX_VALUE;

        for (...) {  // try every possible first cut

            int cost = positions[j+1] - positions[i-1]
                       + dp[i][k-1]
                       + dp[k+1][j];

            dp[i][j] = Math.min(dp[i][j], cost);
        }
    }
}
    }
}
