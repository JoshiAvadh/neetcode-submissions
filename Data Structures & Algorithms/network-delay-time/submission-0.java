class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[] {v, wt});
        }

        int[] dist = new int[n + 1];
  
        for (int i = 0; i <= n; i++) {
            if (i == k) {
                dist[i] = 0;
            } else {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        pq.add(new int[]{k, 0});

        while(!pq.isEmpty()) {

            int curr[] = pq.remove();
            int u = curr[0];
            int wt = curr[1];

            if(wt > dist[u]) {
                continue;
            }

            for(int[] edge : adj.get(u)) {
                int v = edge[0];
                int currWt = edge[1];

                int total = wt + currWt;

                if(total < dist[v]) {
                    dist[v] = total;
                    pq.add(new int[] {v, total});
                }
            }
        }
        int ans = 0;
        for(int i = 1; i < dist.length; i++) {
            if(dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }
        return ans;
    }

}