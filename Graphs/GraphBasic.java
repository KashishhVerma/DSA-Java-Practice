import java.lang.Thread.State;
import java.lang.reflect.Array;
import java.util.*;

public class GraphBasic {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 5));

        graph[1].add(new Edge(1, 0, 5));
         graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));

         graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
         graph[2].add(new Edge(2, 4, 4));

        graph[3].add(new Edge(3, 1, 3));
         graph[3].add(new Edge(3, 2, 1));

     //   graph[4].add(new Edge(4, 2, 4));
        // neighbour
        // for (int i = 0; i < graph[2].size(); i++) {
        // Edge e = graph[2].get(i);
        // System.out.println(e.dest);
        // }
    }

    public static void printBFS(ArrayList<Edge> graph[]) {
        Queue<Integer> q = new LinkedList<>();
        boolean vist[] = new boolean[graph.length];
        q.add(0);
        while (!q.isEmpty()) {
            int curr = q.remove();
            if (!vist[curr]) {
                System.out.println(curr);
                vist[curr] = true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);

                }
            }

        }

    }

    public static void printDFS(ArrayList<Edge> graph[], int curr, boolean visited[]) {
        System.out.println(curr);
        visited[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!visited[e.dest]) {
                printDFS(graph, e.dest, visited);
            }
        }
    }

    public static boolean hasPath(ArrayList<Edge> graph[], int src, int dest, boolean visit[]) {
        if (src == dest)
            return true;
        visit[src] = true;
        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            if (!visit[e.dest] && hasPath(graph, e.dest, dest, visit)) {
                return true;

            }
        }
        return false;
    }

    public static boolean detectCycle(ArrayList<Edge> graph[]) {
        boolean visit[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!visit[i]) {
                if (detectCycleUtil(graph, visit, i, -1)) {
                    return true;
                }
            }
        }
        return false;

    }

    public static boolean detectCycleUtil(ArrayList<Edge> graph[], boolean visit[], int curr, int par) {

        visit[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!visit[e.dest]) {
                if (detectCycleUtil(graph, visit, e.dest, curr)) {
                    return true;
                }
            } else if (visit[e.dest] && e.dest != par) {
                return true;
            }
        }
        return false;
    }

    public static boolean isBipartite(ArrayList<Edge> graph[]) {
        int color[] = new int[graph.length];
        for (int i = 0; i < color.length; i++) {
            color[i] = -1;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < graph.length; i++) {
            if (color[i] == -1) {
                q.add(i);
                color[i] = 0;
                while (!q.isEmpty()) {
                    int curr = q.remove();
                    for (int j = 0; j < graph[curr].size(); j++) {
                        Edge e = graph[curr].get(j);
                        if (color[e.dest] == -1) {
                            int nextCol = color[curr] == 0 ? 1 : 0;
                            color[e.dest] = nextCol;
                            q.add(e.dest);
                        } else if (color[e.dest] == color[curr]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;

    }
        public static boolean directedCycle(ArrayList<Edge> graph[]) {
            boolean visit[]=new boolean[graph.length];
            boolean stack[]=new boolean[graph.length];
            for (int i = 0; i < graph.length; i++) {
                if(!visit[i]){
                   if( directedCycleUtil(graph,i,visit,stack)){
                        return  true;
                    }
                }
            }
            return false;
        }
       public static boolean directedCycleUtil(ArrayList<Edge> graph[],int curr,boolean visit[],boolean stack[]){
        visit[curr]=true;
        stack[curr]=true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e=graph[curr].get(i);
            if (stack[e.dest]) {
                return true;
            }
            if (!visit[e.dest]&&directedCycleUtil(graph,e.dest,visit,stack)) {
                return true;
            }
        }
        stack[curr]=false;
        return false;
       }
       public static void topSort(ArrayList<Edge> graph[]){
        boolean visit[]=new boolean[graph.length];
        Stack<Integer> s=new Stack<>();
        for (int i = 0; i < graph.length; i++) {
            if(!visit[i]){
                topSortUtil(graph,i,visit,s);
            }
        }
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }

       }
         public static void topSortUtil(ArrayList<Edge> graph[],int curr,boolean visit[],Stack<Integer> s){
            visit[curr]=true;
            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e=graph[curr].get(i);
                if(!visit[e.dest]){
                    topSortUtil(graph, e.dest, visit, s);
                }
            }
            s.push(curr);
         }
         public static void printAllPath(ArrayList<Edge> graph[],int src,int dest,String path){
            if(src==dest){
                System.out.print(path+dest);
                return;
            }
            for(
                int i=0;i<graph[src].size();i++){
                Edge e=graph[src].get(i);
                printAllPath(graph, e.dest, dest, path+src);
            }

         }
         public static void  dijkstra(ArrayList<Edge> graph[],int src){
            int dist[]=new int [graph.length];
            for (int i = 0; i < graph.length; i++) {
                if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }
        boolean  visit[]=new boolean[graph.length];

        PriorityQueue<Pair> pq=new PriorityQueue<>();
        pq.add(new Pair(src,0));
        while (pq.isEmpty()) {
            Pair curr=pq.remove();
            if (!visit[curr.n]) {
                visit[curr.n]=true;
                for (int i = 0; i < graph[curr.n].size(); i++) {
                    Edge e=graph[curr.n].get(i);
                    int u=e.src;
                    int v=e.dest;
                    int wt=e.wt;
                    if(dist[u]+wt<dist[v]){
                        dist[v]=dist[u]+wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
                
            }
        }
        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i]+" ");
        }
         }
         static class  Pair implements Comparable<Pair>{
            int n;
            int path;
            public Pair(int n,int path){
                this.n=n;
                this.path=path;
            }
            @Override 
            public int compareTo(Pair p2){
                return this.path-p2.path;
            }
            
         }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        // printBFS(graph);
        // printDFS(graph, 0, new boolean[V]);
        // System.out.println(hasPath(graph, 0, 4, new boolean[V]));
        //System.out.println(detectCycle(graph));
        //System.out.println(isBipartite(graph));
       // System.out.println(directedCycle(graph));
      // topSort(graph);
      // int src=0;
       //int dist=2;
      // printAllPath(graph, src, dist, "");
      int src=0;
      dijkstra(graph, src);

    }
}
