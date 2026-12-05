class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt = 0;
        int maxi = Integer.MIN_VALUE;
        for(int i : nums) {
            if(i == 0) {
                maxi = Math.max(maxi, cnt);
                cnt = 0;
            }
            else cnt++;
        }
        return  Math.max(maxi, cnt);
    }
}