class Solution {
    public int longestSubstring(String s, int k) {
        int maxLen = 0;
        for (int unique = 1; unique <= 26; unique++) {
            int[] freq = new int[26];
            int l = 0, r = 0;
            int cnt = 0, valid = 0;
            while (r < s.length()) {
                int x = s.charAt(r) - 'a';
                if (freq[x] == 0) {
                    cnt++;
                }
                freq[x]++;
                if (freq[x] == k) {
                    valid++;
                }
                while (cnt > unique) {
                    int y = s.charAt(l) - 'a';
                    if (freq[y] == k) {
                        valid--;
                    }
                    freq[y]--;
                    if (freq[y] == 0) {
                        cnt--;
                    }
                    l++;
                }
                if (cnt == unique && valid == unique) {
                    maxLen = Math.max(maxLen, r - l + 1);
                }
                r++;
            }
        }
        return maxLen;
    }
}