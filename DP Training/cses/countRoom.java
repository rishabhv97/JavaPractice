import java.util.Scanner;

public class countRoom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] building = new char[n][m];

        for (int i = 0; i < n; i++) {
            String row = sc.next();

            for (int j = 0; j < m; j++) {
                building[i][j] = row.charAt(j);
            }
        }

        boolean[][] visited = new boolean[n][m];
        int totalRooms = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (building[i][j] == '.' && visited[i][j] == false) {
                    totalRooms++;
                    dfs(building, i, j, visited, n, m);
                }
            }
        }

        System.out.println(totalRooms);
    }

    public static void dfs(char[][] building, int i, int j, boolean[][] visited, int n, int m) {
        visited[i][j] = true;

        if (i - 1 >= 0 && building[i - 1][j] == '.' && visited[i - 1][j] == false) {
            dfs(building, i -1, j, visited, n, m);
        }

        if (i + 1 < n && building[i + 1][j] == '.' && visited[i + 1][j] == false) {
            dfs(building, i + 1, j, visited, n, m);
        }

        if (j - 1 >= 0 && building[i ][j - 1] == '.' && visited[i ][j - 1] == false) {
            dfs(building, i , j - 1 , visited, n, m);
        }

        if (j + 1 < m && building[i ][j + 1] == '.' && visited[i ][j + 1] == false) {
            dfs(building, i , j + 1 , visited, n, m);
        }
    }
}
