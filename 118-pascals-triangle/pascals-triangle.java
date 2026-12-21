
class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> lst = new ArrayList<>();

        if(numRows == 0) return lst;

        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        lst.add(ans);

        for(int i = 0; i < numRows - 1; i++) {
            ans = lst.get(i);

            List<Integer> l1 = new ArrayList<>();

            for(int j = 0; j <= ans.size(); j++) {
                if(j == 0 || j == ans.size()) {
                    l1.add(1);
                } else {
                    l1.add(ans.get(j-1) + ans.get(j));
                }
            }

            lst.add(l1);
        }

        return lst;
    }
}