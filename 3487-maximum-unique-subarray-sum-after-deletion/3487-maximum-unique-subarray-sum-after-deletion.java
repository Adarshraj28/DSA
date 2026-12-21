class Solution {
    public int maxSum(int[] nums) {
        Set<Integer> set = new HashSet<>();

        int maxElement = Integer.MIN_VALUE;
        int sum = 0;

        for (int num : nums){
            maxElement = Math.max(maxElement, num);

            if (num > 0 && set.add(num)){
                sum += num;
            }
        }
        return sum > 0 ? sum : maxElement;
    }
}