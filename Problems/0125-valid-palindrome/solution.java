class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int left = 0;
        int right = s.length()-1;
        while(left < right){
            char ptr1 = s.charAt(left);
            char ptr2 = s.charAt(right);
            if(!( ('a' <= ptr1 && ptr1 <= 'z') || ('0' <= ptr1 && ptr1 <= '9') )) {
                left++;
                continue;
            }
            if(!( ('a' <= ptr2 && ptr2 <= 'z') || ('0' <= ptr2 && ptr2 <= '9') )){
                right--;
                continue;
            }
            if(ptr1 != ptr2) return false;
            left ++;
            right --;
        }
        return true;
    }
}
