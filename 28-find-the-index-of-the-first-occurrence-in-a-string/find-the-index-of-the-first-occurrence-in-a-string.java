class Solution {
    public int strStr(String haystack, String needle) {
        int[] lps = buildLps(needle);
        int matched = 0;

        for (int i = 0; i < haystack.length(); i++) {
            char current = haystack.charAt(i);

            while (matched > 0 && current != needle.charAt(matched)) {
                matched = lps[matched - 1];
            }

            if (current == needle.charAt(matched)) {
                matched++;
            }

            if (matched == needle.length()) {
                return i - needle.length() + 1;
            }
        }

        return -1;
    }

    private int[] buildLps(String pattern) {
        int[] lps = new int[pattern.length()];
        int matched = 0;

        for (int i = 1; i < pattern.length(); i++) {
            while (matched > 0 && pattern.charAt(i) != pattern.charAt(matched)) {
                matched = lps[matched - 1];
            }

            if (pattern.charAt(i) == pattern.charAt(matched)) {
                matched++;
            }

            lps[i] = matched;
        }

        return lps;
    }
}