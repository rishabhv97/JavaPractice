import java.util.ArrayList;
import java.util.Scanner;

class Pair {
    int vertex;
    int weight;

    Pair(int vertex, int weight) {
        this.vertex = vertex;
        this.weight = weight;
    }
}

public class WeightedUnd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total vertices");
        int V = sc.nextInt();

        System.out.println("Enter total edges");
        int E = sc.nextInt();

        int[][] edges = new int[E][3];

        System.out.println("Enter edges (u v weight)");

        for (int i = 0; i < E; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
            edges[i][2] = sc.nextInt();
        }

        ArrayList<ArrayList<Pair>> adjList = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<Pair>());
        }

        for (int i = 0; i < E; i++) {

            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

            
            adjList.get(u).add(new Pair(v, wt));
            adjList.get(v).add(new Pair(u, wt));
        }

        
        for (int i = 0; i < V; i++) {

            System.out.print(i + " : ");

            for (int j = 0; j < adjList.get(i).size(); j++) {

                Pair p = adjList.get(i).get(j);

                System.out.print("(" + p.vertex + ", " + p.weight + ") ");
            }

            System.out.println();
        }

        sc.close();
    }
}