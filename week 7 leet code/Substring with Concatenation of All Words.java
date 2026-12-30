import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || s.isEmpty() || words == null || words.length == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int wordCount = words.length;
        int totalLen = wordLen * wordCount;
        int n = s.length();

        if (n < totalLen) {
            return result;
        }

        Map<String, Integer> targetMap = new HashMap<>();
        for (String w : words) {
            targetMap.put(w, targetMap.getOrDefault(w, 0) + 1);
        }

        for (int offset = 0; offset < wordLen; offset++) {
            Map<String, Integer> windowMap = new HashMap<>();
            int left = offset;
            int matchedWords = 0;

            for (int right = offset; right + wordLen <= n; right += wordLen) {
                String word = s.substring(right, right + wordLen);

                if (targetMap.containsKey(word)) {
                    windowMap.put(word, windowMap.getOrDefault(word, 0) + 1);
                    matchedWords++;

                    while (windowMap.get(word) > targetMap.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        windowMap.put(leftWord, windowMap.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }

                    if (matchedWords == wordCount) {
                        result.add(left);
                        String leftWord = s.substring(left, left + wordLen);
                        windowMap.put(leftWord, windowMap.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }
                } else {
                    windowMap.clear();
                    matchedWords = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}
