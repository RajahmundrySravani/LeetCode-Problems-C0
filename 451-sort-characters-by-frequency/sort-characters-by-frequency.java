class Solution {
    public String frequencySort(String s) {
        TreeMap<Character, Integer> tm = new TreeMap<>();
        for(char c : s.toCharArray()) {
            tm.put(c, tm.getOrDefault(c, 0) + 1);
        }
        List<Character> l = new ArrayList<>(tm.keySet());
        l.sort((k1, k2) -> tm.get(k2) - tm.get(k1));

        StringBuilder sb = new StringBuilder();
        for(char c : l) {
            int cnt = tm.get(c);
            while(cnt-- > 0) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}