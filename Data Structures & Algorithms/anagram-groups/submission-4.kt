// Sorting - 

class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {

        val ret = mutableListOf<List<String>>()

        val sortedStrs = strs.map { String(it.toCharArray().apply { sort() }) }

        val map = mutableMapOf<String, MutableList<String>>()

        for (i in sortedStrs.indices) {
            val valList = map[sortedStrs[i]]

            map.getOrPut(sortedStrs[i]) { mutableListOf() }.add(strs[i])
        }


        return map.values.toList()
    }
}
