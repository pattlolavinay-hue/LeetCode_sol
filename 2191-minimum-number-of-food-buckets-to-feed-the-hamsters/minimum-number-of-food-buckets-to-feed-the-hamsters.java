class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = new char[n];
        for(int i=0; i<n; i++){
            arr[i] = hamsters.charAt(i);
        }
        int cb = 0;
        for(int i=0; i<n; i++){
            if(arr[i]=='H'){
                if((i-1>=0 && arr[i-1]=='B')){
                    continue;
                }else if(i+1<n && arr[i+1]=='.'){
                    cb++;
                    arr[i+1] = 'B';
                }else if(i-1>=0 && arr[i-1]=='.'){
                    cb++;
                    arr[i-1] = 'B';
                }else{
                    return -1;
                }
            }
        }
        return cb;
    }
}