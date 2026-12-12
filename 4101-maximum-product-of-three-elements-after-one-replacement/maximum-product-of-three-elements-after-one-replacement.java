class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        for (int x : nums) {
            long val = Math.abs((long) x);
            if (val >= m1) {
                m2 = m1;
                m1 = val;
            } else if (val > m2) {
                m2 = val;
            }
        }
        return m1 * m2 * 100000L;
    }
}