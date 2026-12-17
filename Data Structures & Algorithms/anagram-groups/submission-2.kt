// Bruteforce -

class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val ret = mutableListOf<List<String>>()

        val listOfMaps = mutableListOf<Map<Char,Int>>()
        for(anagram in strs) {
            val map = mutableMapOf<Char,Int>()

            for(c in anagram) {
                map.put(c,map.getOrDefault(c, 0) + 1)
            }
            listOfMaps.add(map)
        }
        
        // listOfMaps and strs have the same size!
        
        val used = BooleanArray(strs.size)

        for (i in strs.indices) {
            if (used[i]) continue

            val group = mutableListOf(strs[i])

            for (j in i + 1 until strs.size) {
                if (!used[j] && listOfMaps[i] == listOfMaps[j]) {
                    group.add(strs[j])
                    used[j] = true
                }
            }
            ret.add(group)
        }

        return ret
    }
}
