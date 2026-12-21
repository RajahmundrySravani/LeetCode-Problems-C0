class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxLen = Integer.MIN_VALUE;
        HashMap<Integer, Integer> hm = new HashMap<>();
        int l = 0;
        int r = 0;
        while(r < n) {
            hm.put(fruits[r], hm.getOrDefault(fruits[r], 0) + 1);
            while(hm.size() > 2) {
                if(hm.get(fruits[l]) == 1) hm.remove(fruits[l]);
                else {
                    hm.put(fruits[l], hm.getOrDefault(fruits[l], 0) - 1);
                }
                l++;
            }
            if(hm.size() <= 2)
                maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}