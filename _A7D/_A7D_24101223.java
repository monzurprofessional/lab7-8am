// 0 24101223 CSE-09B-10L-L28 24101123
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Solution {
    static PrintWriter pw = new PrintWriter(System.out);
    static int inf = Integer.MAX_VALUE;
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      

      StringTokenizer st = new StringTokenizer(br.readLine());
      int n = Integer.parseInt(st.nextToken());
      int m = Integer.parseInt(st.nextToken());
      int s = Integer.parseInt(st.nextToken());
      int d = Integer.parseInt(st.nextToken());

      int [] weight= new int[n+1];

      st = new StringTokenizer(br.readLine());
      for (int i = 1; i < n; i++) {
        weight[i]=Integer.parseInt(st.nextToken());
      }

      ArrayList<Integer>[] graph = new ArrayList[n+1];
      st = new StringTokenizer(br.readLine());
      for (int i = 0; i < graph.length; i++) {
        graph[i]= new ArrayList<>();
      }

      
      for (int i = 0; i < m; i++) {
        st = new StringTokenizer(br.readLine());
        int src = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());
        graph[src].add(dest);
      }

      int [] dist = dijstra(graph, weight, s);
      System.out.println(Arrays.toString(dist));
      pw.println(dist[d]);
      
      pw.flush();

    }

    static class Pair implements Comparable<Pair>{
        int node, dist;
        public Pair(int n, int p){
            node=n;
            dist=p;
           // cost=c;
        }
        @Override
        public int compareTo(Pair other){
            return this.dist-other.dist;
        }
    }

    static int [] dijstra(ArrayList<Integer>[] graph, int [] weight, int src){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int [] distance = new int[graph.length];
        Arrays.fill(distance, inf);
        distance[src]=weight[src];
        pq.add(new Pair(src, distance[src]));

        while (!pq.isEmpty()){
            Pair curr = pq.remove();
            int u = curr.node;
           // int uw = weight[u];
           int uw = distance[u];
            for (int i = 0; i < graph[u].size(); i++) {
                int neighbour = graph[u].get(i);
                int nw = weight[neighbour];

                if(uw+nw< distance[nw]){
                  distance[nw]=uw+nw;
                  pq.add(new Pair(neighbour, distance[neighbour]));
                }
            }
        }
            
      return distance; 
    }


  }