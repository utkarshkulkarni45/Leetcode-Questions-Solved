class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int without = 0;
        int with = 0;

        for (int j = 0; j < m; j++) {

            if (with < n && s.charAt(with) == t.charAt(j)) {
                with++;
            }

            with = Math.max(with, without + 1);

            if (without < n && s.charAt(without) == t.charAt(j)) {
                without++;
            }

            if (with == n) return true;
        }

        return false;
    }
}