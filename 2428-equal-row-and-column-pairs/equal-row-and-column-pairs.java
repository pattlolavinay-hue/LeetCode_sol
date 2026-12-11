class Solution {
    public int equalPairs(int[][] grid) {
        int c=0, n=grid.length;
        for(int i=0; i<grid.length; i++){
            List<Integer> lst = new ArrayList<>();
            for(int j=0; j<n; j++){
                lst.add(grid[i][j]);
            }
            for(int k=0; k<n; k++){
                List<Integer> lst1 = new ArrayList<>();
                for(int j=0; j<n; j++){
                    lst1.add(grid[j][k]);
                }
                if(lst.equals(lst1)) c++;
            }
        }
        return c;
    }
}