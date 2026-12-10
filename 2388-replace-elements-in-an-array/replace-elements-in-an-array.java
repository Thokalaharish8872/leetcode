class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++)
            map.put(nums[i], i);

        for(int[] op : operations){
            
            int idx1 = map.get(op[0]);
            int idx2 = op[1];

            nums[idx1] = idx2;
            
            map.put(idx2, idx1);
            map.remove(op[0]);
        }

        return nums;
    }
}