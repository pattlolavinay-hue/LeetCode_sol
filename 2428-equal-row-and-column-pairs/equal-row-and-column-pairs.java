class Solution {
    public int equalPairs(int[][] grid) {
        int c=0, n=grid.length;
        // for(int i=0; i<grid.length; i++){
        //     List<Integer> lst = new ArrayList<>();
        //     for(int j=0; j<n; j++){
        //         lst.add(grid[i][j]);
        //     }
        //     for(int k=0; k<n; k++){
        //         List<Integer> lst1 = new ArrayList<>();
        //         for(int j=0; j<n; j++){
        //             lst1.add(grid[j][k]);
        //         }
        //         if(lst.equals(lst1)) c++;
        //     }
        // }
        HashMap<List<Integer>,Integer> hs = new HashMap<>();
        for(int i=0; i<grid.length; i++){
            List<Integer> lst = new ArrayList<>();
            for(int j=0; j<n; j++){
                lst.add(grid[i][j]);
            }
            if(!hs.containsKey(lst)){
                hs.put(lst,1);
            }else{
                hs.put(lst,hs.get(lst)+1);
            }
            
        }
        for(int i=0; i<grid.length; i++){
            List<Integer> lst = new ArrayList<>();
            for(int j=0; j<n; j++){
                lst.add(grid[j][i]);
            }
            if(hs.containsKey(lst)){
                c += hs.get(lst);
            }
        }

        return c;
    }
}