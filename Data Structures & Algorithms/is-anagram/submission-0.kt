// Extra space
// HashMap
// 


class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val map1 = mutableMapOf<Char,Int>()
        val map2 = mutableMapOf<Char,Int>()

        for(char in s) {
            map1[char] = map1.getOrDefault(char, 0) + 1
        }

        for(char in t) {
            map2[char] = map2.getOrDefault(char, 0) + 1
        }

        return map1==map2
    }
}
