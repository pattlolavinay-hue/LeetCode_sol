class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int a[] = new int[n*n];
        int l=0;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                a[l] = matrix[i][j];
                l++;
            }
        }
        Arrays.sort(a);
        return a[k-1];
    }
}