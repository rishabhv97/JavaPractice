import java.util.ArrayList;
import java.util.Scanner;

public class UnweightedDir {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total vertices");
        int V = sc.nextInt();

        System.out.println("Enter total edges");
        int E = sc.nextInt();

        int[][] edges = new int[E][2];

        System.out.println("Enter all directed edges (u v)");

        for (int i = 0; i < E; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<Integer>());
        }

        
        for (int i = 0; i < E; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            adjList.get(u).add(v);
        }

        
        for (int i = 0; i < V; i++) {

            System.out.print(i + " : ");

            for (int j = 0; j < adjList.get(i).size(); j++) {
                System.out.print(adjList.get(i).get(j) + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}