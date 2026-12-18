class Solution {

    fun encode(strs: List<String>): String {
        val delimiter = '#'
        val sb = StringBuilder()
        for (str in strs) {
            sb.append(str.length).append(delimiter).append(str)
        }
        return sb.toString()
    }

    fun decode(str: String): List<String> {
        val delimiter = '#'
        val result = mutableListOf<String>()
        var i = 0

        while (i < str.length) {
            // find the delimiter that ends the length prefix
            var j = i
            while (str[j] != delimiter) j++

            val length = str.substring(i, j).toInt()
            val start = j + 1
            result.add(str.substring(start, start + length))

            i = start + length // jump to the next length prefix
        }
        return result
    }
}