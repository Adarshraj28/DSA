class Solution {
    public int[] findEvenNumbers(int[] digits) {

        int[] freq = new int[10];

        for(int d : digits){
            freq[d]++;
        }
        java.util.List<Integer> list = new java.util.ArrayList<>();
        for(int i = 100; i <= 998; i += 2){
            int a = i / 100;
            int b = (i / 10) % 10;
            int c = i % 10;

            int[] temp = new int[10];
            temp[a]++;
            temp[b]++;
            temp[c]++;

            boolean valid = true;
            for(int j = 0; j < 10; j++){
                if(temp[j] > freq[j]){
                    valid = false;
                    break;
                }
            }
            if(valid){
                list.add(i);
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
