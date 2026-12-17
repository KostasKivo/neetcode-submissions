// Extra Space -
// Use intArray for keys and list of str for values

class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val map = mutableMapOf<String, MutableList<String>>()

        for (str in strs) {
            val arr = IntArray(26)
            for (char in str) {
                arr[char - 'a']++
            }

            val key = arr.joinToString(",")
            map.getOrPut(key) { mutableListOf() }.add(str)
        }

        return map.values.toList()
    }
}
