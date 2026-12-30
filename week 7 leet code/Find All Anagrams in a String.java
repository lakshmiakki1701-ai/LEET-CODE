import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int sLen = s.length();
        int pLen = p.length();

        if (sLen < pLen) {
            return result;
        }

        int[] pCount = new int[26];
        int[] windowCount = new int[26];

        for (int i = 0; i < pLen; i++) {
            pCount[p.charAt(i) - 'a']++;
            windowCount[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(pCount, windowCount)) {
            result.add(0);
        }

        for (int i = pLen; i < sLen; i++) {
            windowCount[s.charAt(i) - 'a']++;
            windowCount[s.charAt(i - pLen) - 'a']--;

            if (Arrays.equals(pCount, windowCount)) {
                result.add(i - pLen + 1);
            }
        }

        return result;
    }
}
