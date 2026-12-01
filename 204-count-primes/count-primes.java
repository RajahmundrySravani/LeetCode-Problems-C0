class Solution {
    public int countPrimes(int n) {
        if(n <= 1) return 0;
        boolean spf[] = new boolean[n + 1];
        Arrays.fill(spf, true);
        spf[0] = false;
        spf[1] = false;
        for(int i = 2; i * i < spf.length; i++) {
            for(int j = i * i; j < spf.length; j += i) {
                if(spf[j]) spf[j] = false;
            }
        }
        int cnt = 0;
        for(int i = 0 ; i < spf.length; i++) {
            if(i != n && spf[i]) cnt++;
        }
        return cnt;
    }
}