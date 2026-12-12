import java.util.*;

class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;

        int[] color = new int[n];
        Arrays.fill(color, -1);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (color[i] == -1) {
                color[i] = 0;
                q.offer(i);

                while (!q.isEmpty()) {
                    int node = q.poll();

                    for (int neighbour : graph[node]) {

                        if (color[neighbour] == -1) {
                            color[neighbour] = 1 - color[node];
                            q.offer(neighbour);
                        }

                        else if (color[neighbour] == color[node]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}