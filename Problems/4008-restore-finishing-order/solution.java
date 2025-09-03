class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int[] res = new int[friends.length];
        int inc = 0;
        List<Integer> temp = Arrays.stream(friends)
                                .boxed()
                                .collect(Collectors.toList());
        for(int i = 0 ; i < order.length; i ++){
            for(int j = 0 ; j < friends.length; j++){
                boolean found = temp.contains(order[i]);
                if(found){
                    res[inc] = order[i];
                    inc+=1;
                    break;
                }
            }
        }
        return res;
    }
}
