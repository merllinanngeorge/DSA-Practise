package Graph;
import java.util.*;

class GraphBFSAndDFS {

    public List<Integer> dfsUsingStack(int V, List<List<Integer>> adj) {
        boolean[] vis = new boolean[V];
        List<Integer> ans = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {

                stack.push(i);

                while (!stack.isEmpty()) {
                    int node = stack.pop();

                    if (!vis[node]) {
                        vis[node] = true;
                        ans.add(node);

                        // Push neighbors in reverse order (to mimic recursive DFS)
                        List<Integer> neighbors = adj.get(node);
                        for (int j = neighbors.size() - 1; j >= 0; j--) {
                            int neighbor = neighbors.get(j);
                            if (!vis[neighbor]) {
                                stack.push(neighbor);
                            }
                        }
                    }
                }
            }
        }

        return ans;
    }

    public List<Integer> bfsOfGraph(int V, List<List<Integer>> adj) {
        boolean[] vis = new boolean[V];
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {

                q.add(i);
                vis[i] = true;

                while (!q.isEmpty()) {
                    int node = q.poll();
                    ans.add(node);

                    for (int neighbor : adj.get(node)) {
                        if (!vis[neighbor]) {
                            vis[neighbor] = true;
                            q.add(neighbor);
                        }
                    }
                }
            }
        }

        return ans;
    }
}

class Main {
    public static void main(String[] args) {

        int V = 5;

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).addAll(Arrays.asList(2, 3, 1));
        adj.get(1).add(0);
        adj.get(2).addAll(Arrays.asList(0, 4));
        adj.get(3).add(0);
        adj.get(4).add(2);

        GraphBFSAndDFS sol = new GraphBFSAndDFS();

        List<Integer> dfs = sol.dfsUsingStack(V, adj);
        List<Integer> bfs = sol.bfsOfGraph(V, adj);

        System.out.println("DFS : " + dfs);
        System.out.println("BFS : " + bfs);
    }
}