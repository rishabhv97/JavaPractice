import java.util.*;
import java.util.Arrays;
import java.io.*;

public class buildingTeams {
   public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {

            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] color = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            if (color[i] == 0) {

                color[i] = 1;

                if (dfs(i, adj, color)) {
                    System.out.println("IMPOSSIBLE");
                    return;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            sb.append(color[i]).append(" ");
        }

        System.out.println(sb);
    }

    public static boolean dfs(int i, ArrayList<ArrayList<Integer>> adj, int[] color) {

        for (int j = 0; j < adj.get(i).size(); j++) {

            int neigh = adj.get(i).get(j);

            if (color[neigh] == 0) {

                color[neigh] = (color[i] == 1) ? 2 : 1;

                if (dfs(neigh, adj, color)) {
                    return true;
                }

            } else if (color[neigh] == color[i]) {
                return true;
            }
        }

        return false;
    }
}
