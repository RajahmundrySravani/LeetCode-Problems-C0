class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int m = p.length();
        int[] freq = new int[26];
        for (int i = 0; i < m; i++) {
            freq[p.charAt(i) - 'a']++;
        }
        int l = 0, r = 0;
        List<Integer> ans = new ArrayList<>();
        while (r < n) {
            freq[s.charAt(r) - 'a']--;
            if (r - l + 1 == m) {
                boolean valid = true;
                for (int i = 0; i < 26; i++) {
                    if (freq[i] != 0) {
                        valid = false;
                        break;
                    }
                }
                if (valid) {
                    ans.add(l);
                }
                freq[s.charAt(l) - 'a']++;
                l++;
            }
            r++;
        }
        return ans;
    }
}