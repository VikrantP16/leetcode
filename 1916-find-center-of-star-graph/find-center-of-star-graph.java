class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] degree = new int[n + 1];

        for (int[] e : edges) {
            degree[e[0]]++;
            degree[e[1]]++;
        }

        for (int node = 1; node <= n; node++) {
            if (degree[node] == n - 1) {
                return node;
            }
        }

        return -1;
    }
}