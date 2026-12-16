class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int l = 0; 
        int r = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        int maxLen = 0;
        while(r < n) {
            char c = s.charAt(r);
            if(hm.containsKey(c) && hm.get(c) >= l) {
                l = hm.get(c) + 1;
            }
            hm.put(c, r);
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}