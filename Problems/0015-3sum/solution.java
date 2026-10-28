class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {

            // Skip duplicate values for the first number to avoid duplicate triplets.
            // Example: If nums[i] == nums[i-1], we already checked all triplets
            // starting with this number in the previous iteration.
            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            // 3Sum requires: nums[i] + nums[left] + nums[right] = 0
            // Rearranging: nums[left] + nums[right] = -nums[i]
            int target = -nums[i];

            // Two pointers: search for two numbers that add up to target.
            // Start left AFTER i so we don't reuse the same element.
            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = nums[left] + nums[right];

                if (sum > target) {
                    // Sum is too large, so move right pointer left
                    // to get a smaller value (since the array is sorted).
                    right--;

                } else if (sum < target) {
                    // Sum is too small, so move left pointer right
                    // to get a larger value.
                    left++;

                } else {
                    // Found a valid triplet!
                    // nums[i] + nums[left] + nums[right] == 0

                    // Skip duplicate values at the left pointer.
                    // This prevents adding the same triplet multiple times.
                    while (left < right && nums[left] == nums[left + 1]) left ++;

                    // Skip duplicate values at the right pointer.
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    // Add the valid triplet to our result.
                    // -target is the same as nums[i].
                    res.add(new ArrayList<>(Arrays.asList(-target, nums[left], nums[right])));
                    // Move BOTH pointers inward to look for the next unique triplet.
                    left++;
                    right--;
                }
            }
        }
        return res;
    }

}
