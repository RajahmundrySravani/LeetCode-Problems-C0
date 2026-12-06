class Solution {
    public int firstMissingPositive(int[] a) {
        int n = a.length;
        int sum = 0;
        HashSet<Integer> hs = new HashSet<>();
		for(int i : a) {
			hs.add(i);
		}
		for(int i = 1; i <= n; i++) {
            if(!hs.contains(i)) return i;
        }
        return n + 1;
    }
}