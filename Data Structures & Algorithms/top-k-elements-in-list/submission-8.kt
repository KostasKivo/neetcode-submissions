// Extra Space - O(nlogn) - Map ordered by values
// We need to count frequencies and deliver k top elements can we do better?

// Bucketsort - 

class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {

        val ret = mutableMapOf<Int,Int>()

        for(num in nums) {
            ret[num] = ret.getOrDefault(num, 0) + 1
        }

        return ret.entries
            .sortedByDescending { it.value }
            .take(k)
            .map { it.key }
            .toIntArray()
    }
}
