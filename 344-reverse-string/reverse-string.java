class Solution {
    public void reverseString(char[] a) {
        // char[] a = s.toCharArray();
        int i = 0;
        int j = a.length - 1;
        while(i < j) {
            char t = a[i];
            a[i] = a[j];
            a[j] = t;
            i++;
            j--;
        }

    }
}