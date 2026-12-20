class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums){
            set.add(num);
        }
        List<Integer> list = new ArrayList<>(set);

        Collections.sort(list, Collections.reverseOrder());
        int n = Math.min(k, list.size());
        int[] ans = new int[n];

        for (int i = 0; i < n; i++){
            ans[i] = list.get(i);
        }
        return ans;
    }
}