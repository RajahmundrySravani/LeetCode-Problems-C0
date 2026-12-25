class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0;
        int n = s.length();
        int maxLen = 0;
        int changes = 0;
        int maxF = 0;
        int[] hm = new int[26];
        while(r < n) {
            hm[s.charAt(r) - 'A']++;
            maxF = Math.max(maxF, hm[s.charAt(r) - 'A']);
            changes = (r - l + 1) - maxF;
            if(changes > k) {
                hm[s.charAt(l) - 'A']--;
                l++;
                changes = (r - l + 1) - maxF;
            }
            if(changes <= k)
                maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}