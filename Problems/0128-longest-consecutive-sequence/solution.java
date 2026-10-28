class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        int max = 0;
        for(int i: nums) {
            hs.add(i);
        }
        for(int n: hs){
            if(!hs.contains(n-1)) { // Start of a Sequence
                int length = 0;
                while (hs.contains(n + length)){
                    length++;
                }
                max = Math.max(max, length);
            }
        }
        return max;
    }
}
