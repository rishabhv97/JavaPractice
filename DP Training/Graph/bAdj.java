import java.util.*;

public class bAdj {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        N++;

        int[][] edges = new int[M][2];

        for(int i=0; i< M ; i++){
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        ArrayList<ArrayList<Integer>> adjList = new ArrayList<ArrayList<Integer>>(N);

        for(int i= 0 ; i < N ; i++){
            adjList.add(new ArrayList<Integer>());
        }

        for(int i=0; i < M ; i++){
            int u = edges[i][0];
            int v = edges[i][1];

            

            adjList.get(u).add(v);
            adjList.get(v).add(u);

        }

        for(int i =1 ; i < N ; i++){
            Collections.sort(adjList.get(i));

            System.out.print(adjList.get(i).size() + " ");

            for(int j =0 ; j< adjList.get(i).size() ; j++){
                System.out.print((adjList.get(i).get(j)) + " ");
            }

            System.out.println();
        }
    }
}
