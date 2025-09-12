class Solution {
    public String sortVowels(String s) {
        char[] c = s.toCharArray();
        List<Character> vowels = new ArrayList<>();
        for (char ch : c) {
            if(isVowel(ch))vowels.add(ch);
        }
        Collections.sort(vowels);

        int id = 0;
        for (int i = 0; i < c.length; i++) {
            if (isVowel(c[i])) {
                c[i] = vowels.get(id++);
            }
        }
        
        return new String(c);
    }
    
    private boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}

