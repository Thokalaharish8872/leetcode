class Solution {
    private int findCeil(int[] nums, int target){
        int left = 0, right = nums.length - 1, ceil = -1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(nums[mid] <= target){
                left = mid + 1;
            }
            else{
                right = mid - 1;
                ceil = mid;
            }
        }

        return ceil;
    }
    public int minDeletion(String s, int k) {
        int[] nums = new int[26];

        for(char ch : s.toCharArray())
            nums[ch - 'a']++;

        Arrays.sort(nums);

        int st = findCeil(nums, 0);
        int windowsToRemove = 26 - st - k;
        int removedKeys = 0;

        while(windowsToRemove-- > 0)
            removedKeys += nums[st++];

        return removedKeys;
    }
}