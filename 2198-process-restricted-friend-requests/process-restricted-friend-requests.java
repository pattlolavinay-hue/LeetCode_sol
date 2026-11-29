class Solution {
    int [] parent;
    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        boolean[] bool = new boolean[requests.length];
        for(int i=0; i<requests.length; i++){
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);
            boolean res = true;

            for(int j=0; j<restrictions.length; j++){
                int a = find(restrictions[j][0]);
                int b = find(restrictions[j][1]);
                if((u==a && v==b) || (u==b && v==a)){
                    res = false;
                    break;
                }
            }
            if(res){
                parent[u] = v;
                bool[i] = true;
            }
        }
        return bool;
    }
}