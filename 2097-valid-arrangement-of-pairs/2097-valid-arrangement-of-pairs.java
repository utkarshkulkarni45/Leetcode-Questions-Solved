
class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, List<Integer>> adj = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Build directed graph
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's Algorithm
        dfs(start);

        // Reverse Eulerian path
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node) {

        List<Integer> edges = adj.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(next);
        }

        path.add(node);
    }
}
