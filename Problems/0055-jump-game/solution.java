class Solution {
    Boolean[] mem = new Boolean[10001];

    boolean dp(int[] arr, int index){
        if(arr.length - 1 == index) {
            return true;
        } else if (arr.length - 1 < index) {
            return false;
        }
        if(mem[index] != null) return mem[index];

        for(int i = 1; i <= arr[index]; i ++ ) {
            if (dp(arr, index + i)) {
                return mem[index] = true;
            }
        }
        return mem[index] = false;
    }

    public boolean canJump(int[] nums) {
        return dp(nums, 0);   
    }
}
