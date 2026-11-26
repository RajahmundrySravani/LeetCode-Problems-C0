class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] s = new String[n];
        int c1 = 0;
        int c2 = 0;
        for(int i = 0; i < n - 1; i++) {
            if(rain[i] == 1) {
                if(rain[i + 1] == 1) {
                    if(c1 <= c2) {
                        s[i] = "Alice";
                        c1++;
                    }
                    else {
                        s[i] = "Bob";
                        c2++;
                    }
                }
                else {
                    s[i] = "Bob";
                    c2++;
                }
            }
            else s[i] = "None";
        }
        if(rain[n - 1] == 1) s[n - 1] = "Bob";
        else s[n - 1] = "None";
        return s;
    }
}