class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        visited[0] = true;
        int count = 1;
        while (!queue.isEmpty()){
            int room = queue.poll();
            for (int key : rooms.get(room)){
                if (!visited[key]){
                    visited[key] = true;
                    count++;
                    queue.add(key);
                }
            }
        }
       return count == n;
    }
}