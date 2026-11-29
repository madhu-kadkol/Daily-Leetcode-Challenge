class Solution {
    int[] parent;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int pu = find(u);
            int pv = find(v);
            if (pu == pv) {
                ans[i] = true;
                continue;
            }
            boolean valid = true;
            for (int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);
                if ((pu == x && pv == y) ||
                    (pu == y && pv == x)) {
                    valid = false;
                    break;
                }
            }
            ans[i] = valid;
            if (valid) {
                parent[pu] = pv;
            }
        }
        return ans;
    }
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}