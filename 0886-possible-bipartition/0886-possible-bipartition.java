class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++){
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < dislikes.length; i++){
            int u = dislikes[i][0];
            int v = dislikes[i][1];
            adj[u].add(v);
            adj[v].add(u);
        }
        int[] color = new int[n + 1];
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++){
            if (color[i] == 0){
                q.add(i);
                color[i] = 1;
                while (!q.isEmpty()){
                    int curr = q.poll();
                    for (int j = 0; j < adj[curr].size(); j++){
                        int neighbour = adj[curr].get(j);
                        if (color[neighbour] == 0){
                            color[neighbour] = -color[curr];
                            q.add(neighbour);
                        } else if (color[neighbour] == color[curr]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}