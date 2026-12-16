class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        List<StringBuilder>[] buckets = new List[26];

        for (int i = 0; i < 26; i++){
            buckets[i] = new ArrayList<>();
        }
        for (String word : words){
            if (word.length() == 0) continue;
            buckets[word.charAt(0) - 'a']
                .add(new StringBuilder(word.substring(1)));
        }
        int count = 0;
        for (char c : s.toCharArray()){
            List<StringBuilder> bucket = buckets[c - 'a'];
            buckets[c - 'a'] = new ArrayList<>();
            for (StringBuilder word : bucket) {
                if (word.length() == 0) {
                    count++;
                } 
                else{
                    char next = word.charAt(0);
                    StringBuilder remaining =
                        new StringBuilder(word.substring(1));

                    buckets[next - 'a'].add(remaining);
                }
            }
        }
        return count;
    }
}
