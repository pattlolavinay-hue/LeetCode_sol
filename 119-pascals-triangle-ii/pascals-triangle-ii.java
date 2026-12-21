class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> lst = new ArrayList<>();
        lst.add(1);
        for(int i=1; i<=rowIndex; i++){
            List<Integer> ans = new ArrayList<>();
            for(int j=0; j<=lst.size(); j++){
                if(j==0 || j==lst.size()){
                    ans.add(1);
                }else{
                    ans.add(lst.get(j-1) + lst.get(j));
                }
            }
            lst = ans;
        }
        return lst;
    }
}