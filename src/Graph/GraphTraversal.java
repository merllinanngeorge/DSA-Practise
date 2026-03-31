package Graph;

import java.util.*;

public class GraphTraversal {
    public static void dfs(int node, List<List<Integer>> adj, boolean vis[], ArrayList<Integer> ans)
    {
        ans.add(node);
        vis[node] = true;

        for(int neighbour : adj.get(node))
        {
            if(!vis[neighbour])
                dfs(neighbour, adj, vis, ans);
        }
    }
    public static List<Integer> dfsOfGraph(int V, List<List<Integer>> adj)
    {
        boolean vis[] = new boolean[V];
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<V; i++)
        {
            if(!vis[i])
                dfs(i, adj, vis, ans);
        }
        return ans;
    }

    public static void bfs(int node, List<List<Integer>> adj, boolean vis[], ArrayList<Integer> ans)
    {
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        vis[node] = true;

        while(!q.isEmpty())
        {
            int current = q.poll();
            ans.add(current);

            for(int neighbour : adj.get(current))
            {
                if(!vis[neighbour])
                {
                    vis[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }
    }
    public static List<Integer> bfsOfGraph(int V, List<List<Integer>> adj)
    {
        boolean vis[] = new boolean[V];
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<V; i++)
        {
            if(!vis[i])
                bfs(i, adj, vis, ans);
        }
        return ans;
    }
    public static void main(String[] args) {
        int V = 5;
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<V; i++)
            adj.add(new ArrayList<>());
        adj.get(0).addAll(Arrays.asList(2,3,1));
        adj.get(1).add(0);
        adj.get(2).addAll(Arrays.asList(0,4));
        adj.get(3).add(0);
        adj.get(4).add(2);

        List<Integer> bfs = GraphTraversal.bfsOfGraph(V,adj);
        List<Integer> dfs = GraphTraversal.dfsOfGraph(V,adj);

        System.out.println("BFS : "+bfs);
        System.out.println("DFS : "+dfs);
    }
}
