class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<score.length; i++){
            pq.offer(score[i]);
        }
        int f=1, r=4;
        String[] rank = new String[n];
        while(!pq.isEmpty()){
            int z = pq.poll();
            for(int i=0; i<n; i++){
                if(score[i] == z){
                    if(f==1){
                        rank[i] = "Gold Medal";
                        f++;
                    }else if(f==2){
                        rank[i] = "Silver Medal";
                        f++;
                    }else if(f==3){
                        rank[i] = "Bronze Medal";
                        f++;
                    }else{
                        rank[i] = Integer.toString(r);
                        r++;
                    }
                }
            }
        }
        return rank;
    }
}