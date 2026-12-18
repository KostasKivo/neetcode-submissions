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
        var entryStart = 0

        while (entryStart < str.length) {
            // find the delimiter that ends the length prefix
            var delimiterIndex = entryStart
            while (str[delimiterIndex] != delimiter) delimiterIndex++

            val length = str.substring(entryStart, delimiterIndex).toInt()
            val contentStart = delimiterIndex + 1
            val contentEnd = contentStart + length

            result.add(str.substring(contentStart, contentEnd))
            entryStart = contentEnd // jump to the next length prefix
        }
        return result
    }
}