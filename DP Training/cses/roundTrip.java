import java.io.*;
import java.util.*;
import java.util.Arrays;

public class roundTrip {
    public static void main(String[] args) throws IOException {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        

        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();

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

        boolean[] visited = new boolean[n + 1];
        ArrayList<Integer> res = new ArrayList<>();

        int[] parent = new int[n + 1];
        Arrays.fill(parent, -1);

        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                if (dfs(i, visited, adj, res, parent)) {
                    System.out.println(res.size());

                    for (int j = 0; j < res.size(); j++) {
                        System.out.print(res.get(j) + " ");
                    }
                    return;

                }

            }
        }

        System.out.println("IMPOSSIBLE");
    }

    public static boolean dfs(int i, boolean[] visited, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res,
            int[] parent) {

        visited[i] = true;

        for (int j = 0; j < adj.get(i).size(); j++) {
            int neigh = adj.get(i).get(j);

            if (!visited[neigh]) {
                parent[neigh] = i;
                if (dfs(neigh, visited, adj, res, parent)) {
                    return true;
                }
            } else if (parent[i] != neigh) {

                int start = neigh;
                res.add(start);
                int curr = i;

                while (curr != start) {
                    res.add(curr);
                    curr = parent[curr];
                }

                res.add(start);

                return true;
            }
        }

        return false;

    }
}
