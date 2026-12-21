class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return fun(nums, k) - fun(nums, k - 1);
    }

    public int fun(int[] nums, int k) {
        if (k < 0) return 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        int l = 0, r = 0, cnt = 0;
        int ans = 0;
        while (r < nums.length) {
            hm.put(nums[r], hm.getOrDefault(nums[r], 0) + 1);
            if (hm.get(nums[r]) == 1) cnt++;
            while (cnt > k) {
                hm.put(nums[l], hm.get(nums[l]) - 1);
                if (hm.get(nums[l]) == 0) {
                    cnt--;
                    hm.remove(nums[l]);
                }
                l++;
            }
            ans += r - l + 1;
            r++;
        }
        return ans;
    }
}