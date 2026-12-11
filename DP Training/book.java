import java.util.Scanner;

public class book {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int budget = sc.nextInt();

        int price[] = new int[n];
        int pages[] = new int[n];

        for(int i = 0; i<n ; i++){
            price[i] = sc.nextInt();
            
        }

        for(int i = 0; i<n ; i++){
            pages[i] = sc.nextInt();

        }

        int dp[][] = new int[n+1][budget +1];

        for(int i=1; i<=n ; i++){
            for(int j=1; j<=budget ;j++){
                if (price[i-1] <= budget) {
                    dp[i][j] = Math.max(dp[i-1][j], pages[i-1] + dp[i-1][j-price[i-1]]);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        System.out.println(dp[n][budget]);
    }
}
