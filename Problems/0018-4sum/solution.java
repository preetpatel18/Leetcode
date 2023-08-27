class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {

            if (i != 0 && nums[i] == nums[i - 1])
                continue;

            for (int j = i + 1; j < n; j++) {

                if (j != i + 1 && nums[j] == nums[j - 1])
                    continue;
                int k = j + 1;
                int l = n - 1;
                while (k < l) {
                    long sum = nums[i];
                    sum += nums[j];
                    sum += nums[k];
                    sum += nums[l];
                    if (sum < target) {
                        k++;
                    } else if (sum > target) {
                        l--;
                    } else {
                        List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                        ans.add(temp);
                        k++;
                        l--;
                        while (k < l && nums[k] == nums[k - 1])
                            k++;
                        while (k < l && nums[l] == nums[l + 1])
                            l--;
                    }
                }
            }
        }
        return ans;
        // List<List<Integer>> re = new ArrayList<>();

        // for(int i = 0; i<nums.length-3; i++){
        //     for(int j = i+1; j<nums.length-2; j++)
        //         for(int k = j+1; k<nums.length-1; k++)
        //             for(int l = k+1; l<nums.length;l++){
        //                  List<Integer> index = new ArrayList<>();
        //                 index.add(nums[i]);
        //                 index.add(nums[j]);
        //                 index.add(nums[k]);
        //                 index.add(nums[l]);
        //                 if(nums[i]+nums[j]+nums[k]+nums[l] == target){
        //                     boolean b = false;
        //                     Collections.sort(index);
        //                     for(int p = 0; p < re.size();p++){
        //                         if(re.get(p).equals(index)){
        //                             b = true;
        //                             break;
        //                         }   
        //                     }
        //                     if(!b){
        //                         re.add(index);
        //                     }
        //                 }
        //             }
        // }
        // return re;
    }
}
