class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int maxLen = 0;
        int l = 0;
        int r = 0;
        int zeros = 0;
        while(r < n) {
            if(nums[r] == 0) {
                if(zeros < k)
                    zeros++;
                else {
                    while(nums[l] != 0) {
                        l++;
                    }
                    l++;
                }
            }
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}