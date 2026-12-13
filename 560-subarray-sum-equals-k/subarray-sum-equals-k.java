class Solution {
    public int subarraySum(int[] a, int tar) {
        int n = a.length;
        int sum = 0;
		int ans = 0;
		HashMap<Integer, Integer> hm = new HashMap<>();
		hm.put(0, 1);
		for(int i = 0; i < n; i++) {
			sum += a[i];
			if(hm.containsKey(sum - tar)) {
				ans += hm.get(sum - tar);
			}
			hm.put(sum, hm.getOrDefault(sum, 0) + 1);
		}
		return ans;
	}

}