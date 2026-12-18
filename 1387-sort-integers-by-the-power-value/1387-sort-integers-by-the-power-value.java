class Solution {
    Map<Integer, Integer> dp = new HashMap<>();

    public int getKth(int lo, int hi, int k){
        dp.put(1, 0);
        List<Integer> list = new ArrayList<>();

        for (int i = lo; i <= hi; i++){
            list.add(i);
        }
        list.sort((a, b) -> {
            int pa = power(a);
            int pb = power(b);

            if (pa == pb){
                return Integer.compare(a, b);
            }
            return Integer.compare(pa, pb);
        });
        return list.get(k - 1);
    }
    private int power(int n){
        if (dp.containsKey(n)){
            return dp.get(n);
        }
        int result;

        if (n % 2 == 0){
            result = 1 + power(n / 2);
        } 
        else{
            result = 1 + power(3 * n + 1);
        }
        dp.put(n, result);

        return result;
    }
}
