import java.util.Arrays;

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
    }

    public int minValidStrings(String[] words, String target) {

        TrieNode root = new TrieNode();

        // Build the Trie
        for (String word : words) {
            TrieNode node = root;

            for (char ch : word.toCharArray()) {
                int index = ch - 'a';

                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }

                node = node.children[index];
            }
        }

        int n = target.length();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        // Dynamic Programming
        for (int i = 0; i < n; i++) {

            if (dp[i] == Integer.MAX_VALUE) {
                continue;
            }

            TrieNode node = root;

            for (int j = i; j < n; j++) {

                int index = target.charAt(j) - 'a';

                if (node.children[index] == null) {
                    break;
                }

                node = node.children[index];

                dp[j + 1] = Math.min(
                    dp[j + 1], dp[i] + 1
                );
            }
        }

        return dp[n] == Integer.MAX_VALUE ? -1 : dp[n];
    }
}