class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        
        // Store the Freq:
        for(int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        

        // Create a Array of ArrayLists.
        ArrayList<Integer>[] bucket = new ArrayList[nums.length+1];
        for(int i = 0; i < bucket.length; i ++) {
            bucket[i] = new ArrayList<>();
        }

        // Store each Array of ArrayLists in a Bucket and then just traverse through right to left to get all the k values.
        for(Map.Entry<Integer, Integer> e: freq.entrySet()) {
            int value = e.getValue(); // Freq Number
            int key = e.getKey(); // Element
            bucket[value].add(key);
        }

        int[] result = new int[k];
        int iterator = 0;
        for(int i = nums.length; i >= 0; i --){
            if(bucket[i].size() == 0) continue;
            while(bucket[i].size() > 0 && k > 0) {
                result[iterator] = bucket[i].get(0);
                bucket[i].remove(0);
                iterator++;
                k--;
            }
        }
        return result;

        // // Store it in Min Heap and Pop whenever it exceeds the length k.
        // PriorityQueue<int[]> pq = new PriorityQueue<>(
        //     (a,b) -> Integer.compare(a[0], b[0])
        // ); // freq, Value
        // for(Map.Entry<Integer, Integer> entry: freq.entrySet()){
        //     pq.offer(new int[]{entry.getValue(), entry.getKey()});
        //     if(pq.size() > k) {
        //         pq.poll();
        //     }
        // }
        
        // // Result:
        // int[] result = new int[k];
        // for(int i = 0; i < k; i ++) {
        //     result[i] = pq.poll()[1];
        // }
        // return result;
    }
}
