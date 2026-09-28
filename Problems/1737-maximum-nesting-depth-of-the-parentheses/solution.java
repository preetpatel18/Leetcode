class Solution {
    public int maxDepth(String s) {
        int max = 0;
        int counter = 0;
        for(char i: s.toCharArray()){
            if(i == '('){
                counter++;
            }else if(i == ')'){
                counter--;
            }
            max = Math.max(max, counter);
        }
        return max;
    }
}
