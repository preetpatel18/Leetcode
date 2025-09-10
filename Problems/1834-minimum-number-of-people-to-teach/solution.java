class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        Set<Integer> brokenUsers = new HashSet<>();

        // Step 1: Find users in friendships who cannot communicate
        for (int[] f : friendships) {
            int u = f[0] - 1; // adjust index
            int v = f[1] - 1;
            Set<Integer> l1 = new HashSet<>();
            for (int lang:languages[u]) l1.add(lang);

            Set<Integer> l2 = new HashSet<>();
            for (int lang:languages[v]) l2.add(lang);
            l1.retainAll(l2);
            if (l1.isEmpty()) {
                brokenUsers.add(u);
                brokenUsers.add(v);
            }
        }
        if(brokenUsers.size() == 0) return 0;

        Map<Integer, Integer> freq = new HashMap<>();
        for (int user : brokenUsers) {
            for (int lang : languages[user]) {
                freq.put(lang, freq.getOrDefault(lang, 0) + 1);
            }
        }
        int maxKnown = 0;
        for (int count : freq.values()) {
            maxKnown = Math.max(maxKnown, count);
        }

        return brokenUsers.size() - maxKnown;
    }
}
