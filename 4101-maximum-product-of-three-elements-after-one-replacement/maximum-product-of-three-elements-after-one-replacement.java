class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;

        for (int num : nums) {
            long x = Math.abs((long) num);

            if (x >= first) {
                second = first;
                first = x;
            } else if (x > second) {
                second = x;
            }
        }

        return first * second * 100000L;
    }
}