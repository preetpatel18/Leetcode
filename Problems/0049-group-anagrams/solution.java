class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hm = new HashMap<>();
        for(int i = 0; i < strs.length; i ++) {
            int[] s = new int[26];
            for(int j = 0; j < strs[i].length(); j ++) {
                s[strs[i].charAt(j)-'a']++;
            }
            String key = Arrays.toString(s);
            hm.computeIfAbsent(key, l -> new ArrayList<>()).add(strs[i]);
        }
        List<List<String>> result = new ArrayList<>(hm.values());
        return result;
    }
}
