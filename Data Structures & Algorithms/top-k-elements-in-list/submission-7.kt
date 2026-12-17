// Min-heap: O(n + u log k) time, O(u + k) space

class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val freq = HashMap<Int, Int>()
        for (n in nums) freq.merge(n, 1, Int::plus)

        val heap = PriorityQueue<Map.Entry<Int, Int>>(compareBy { it.value })
        for (entry in freq.entries) {
            heap.add(entry)
            if (heap.size > k) heap.poll() // drop the least frequent
        }

        return IntArray(heap.size) { heap.poll().key }
    }
}
