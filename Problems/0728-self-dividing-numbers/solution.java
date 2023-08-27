class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
         List<Integer> num = new ArrayList<>();
        if(left-right == 0){
            return num;
        }
        if(right-left == 1){
            num.add(1);
            return num;
        }
        for(int i = left; i<=right;i++){
            if(check(i)){
                num.add(i);
            }
        }
        return num;
    }

    public boolean check(int i){
        String s = i+"";
        for(int k = 0; k < s.length();k++){
            int j = Integer.parseInt(s.charAt(k)+"");
            if(j == 0 || i%j !=0){
                return false;
            }
        }
        return true;
    }
}
