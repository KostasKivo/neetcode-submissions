class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val map = mutableMapOf<Int, Int>()
        for(i in nums.indices) {
            map.put(nums[i],i)
        }

        for(i in nums.indices) {
            val secondNum = target - nums[i]
            if(map.containsKey(secondNum) && i != map[secondNum]) {
                val secondNumOffSet = map[secondNum]!!
                return intArrayOf(i, secondNumOffSet)
            }
        }

        return intArrayOf(0,0)
    }
}
