class Solution {
    public boolean isPalindrome(String s) {
        char[] a = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(char c : a) {
            if(Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        String s1 = sb.toString();
        if(sb.reverse().toString().equals(s1)) return true;
        else return false;
        
    }
}