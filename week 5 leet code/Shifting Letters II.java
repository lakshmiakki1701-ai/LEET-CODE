class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1];

        for (int[] shiftOp : shifts) {
            int start = shiftOp[0];
            int end = shiftOp[1];
            int delta = (shiftOp[2] == 1) ? 1 : -1;

            diff[start] += delta;
            diff[end + 1] -= delta;
        }

        StringBuilder result = new StringBuilder(n);
        int netShift = 0;

        for (int i = 0; i < n; i++) {
            netShift += diff[i];
            int normalizedShift = ((netShift % 26) + 26) % 26;
            char baseChar = s.charAt(i);
            char nextChar = (char) ('a' + (baseChar - 'a' + normalizedShift) % 26);
            result.append(nextChar);
        }

        return result.toString();
    }
}
