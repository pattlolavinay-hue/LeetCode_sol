class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            hm.put(nums[i],i);
        }
        for(int i=0; i<operations.length; i++){
            int k = hm.get(operations[i][0]);
            hm.remove(operations[i][0]);
            hm.put(operations[i][1],k);
        }
        for(int key : hm.keySet()){
            int k = hm.get(key);
            nums[k] = key;
        }
        return nums;
    }
}