// // public class traversalTechniques {
    
// // }


// import java.util.*;

// class Solution {
//     private List<List<Integer>> buildGraph(int V, List<List<Integer>> edges) {
//         List<List<Integer>> adj = new ArrayList<>();
//         for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
//         for (List<Integer> e : edges) {
//             int u = e.get(0), v = e.get(1);
//             adj.get(u).add(v);
//             adj.get(v).add(u);
//         }
//         return adj;
//     }

//     private void dfs(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> result) {
//         visited[node] = true;
//         result.add(node);
//         for (int next : adj.get(node)) {
//             if (!visited[next]) dfs(next, adj, visited, result);
//         }
//     }

//     public List<Integer> dfsOfGraph(int V, List<List<Integer>> edges) {
//         List<List<Integer>> adj = buildGraph(V, edges);
//         boolean[] visited = new boolean[V];
//         List<Integer> result = new ArrayList<>();
//         dfs(0, adj, visited, result);
//         return result;
//     }

//     public List<Integer> bfsOfGraph(int V, List<List<Integer>> edges) {
//         List<List<Integer>> adj = buildGraph(V, edges);
//         boolean[] visited = new boolean[V];
//         List<Integer> result = new ArrayList<>();
//         Queue<Integer> queue = new LinkedList<>();

//         visited[0] = true;
//         queue.offer(0);

//         while (!queue.isEmpty()) {
//             int node = queue.poll();
//             result.add(node);
//             for (int next : adj.get(node)) {
//                 if (!visited[next]) {
//                     visited[next] = true; 
//                     queue.offer(next);
//                 }
//             }
//         }
//         return result;
//     }
// }

//tc: O(V + E) for both DFS and BFS, where V is the number of vertices and E is the number of edges.
//sc: O(V) for the visited array and the result list, where V is the number of vertices.
