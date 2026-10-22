class Solution {
    public int minDeletions(String s) {
        int[] freq = new int[26];
        for(int i: s.toCharArray()){
            freq[i-97]++;
        }

        HashSet<Integer> hs = new HashSet<>();
        int deletion = 0;
        for(int i = 0; i < freq.length; i ++ ){
            while(freq[i] > 0 && hs.contains(freq[i])){
                freq[i]--;
                deletion++;
            }
            hs.add(freq[i]);
        }
        return deletion;
    }
}
