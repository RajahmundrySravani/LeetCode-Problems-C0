class Solution {
    public int numberOfSubstrings(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int l = 0;
        int cnt = 0;
        for (int r = 0; r < n; r++) {
            freq[s.charAt(r) - 'a']++;

            while (freq[s.charAt(r) - 'a'] >= k) {
                cnt += n - r;
                freq[s.charAt(l) - 'a']--;
                l++;
            }
        }
        return cnt;
    }
}