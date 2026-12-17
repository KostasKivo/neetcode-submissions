class Solution {
    public boolean hasDuplicate(int[] nums) {
        long[] seen = new long[(2_000_000_000 >> 6) + 1];
        for (int x : nums) {
            int v = x + 1_000_000_000;   // shift to 0..2*10^9
            int word = v >> 6;           // same as v / 64
            long mask = 1L << (v & 63);  // bit v % 64
            if ((seen[word] & mask) != 0) return true;
            seen[word] |= mask;
        }
        return false;
    }
}