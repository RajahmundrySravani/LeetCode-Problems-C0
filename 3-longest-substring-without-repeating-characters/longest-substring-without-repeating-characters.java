class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxi = 0;
		int l = 0;
		int r = 0;
		int n = s.length();
		HashSet<Character> hs = new HashSet<>();
		while(r < n) {
		    char c = s.charAt(r);
		    while(hs.contains(c)) {
		        hs.remove(s.charAt(l));
		        l++;
		    }
		    hs.add(c);
		    maxi = Math.max(maxi, r - l + 1);
		    r++;
		}
		return maxi;
    }
}