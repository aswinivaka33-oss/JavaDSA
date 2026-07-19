package org.example.Trie;


public class Trie {
    private final TrieNode root = new TrieNode();

    // Tracks total words in Trie to handle empty/single word edge cases
    private int wordCount = 0;

    // Helper method to insert words and count them
    public void insert(String word) {
        if (word == null || word.isEmpty()) return;
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
        if (!current.isEndOfWord) {
            current.isEndOfWord = true;
            wordCount++;
        }
    }

    /**
     * Finds the longest common prefix among all words stored in the Trie.
     * @return The longest common prefix string.
     */
    public String findLongestCommonPrefix() {
        // Edge Case: If Trie is empty, there is no common prefix
        if (wordCount == 0) {
            return "";
        }

        StringBuilder lcp = new StringBuilder();
        TrieNode current = root;

        // Traverse down while there is exactly one choice and no word ends
        while (true) {
            // Condition 1: If the current node marks the end of a word, we must stop
            if (current.isEndOfWord) {
                break;
            }

            int childCount = 0;
            int nextIndex = -1;

            // Count how many children the current node has
            for (int i = 0; i < 26; i++) {
                if (current.children[i] != null) {
                    childCount++;
                    nextIndex = i; // Remember the index of the child
                }
            }

            // Condition 2: If there are 0 children or a split (> 1 children), we stop
            if (childCount != 1) {
                break;
            }

            // Move to the single child node and append the character
            current = current.children[nextIndex];
            lcp.append((char) (nextIndex + 'a'));
        }

        return lcp.toString();
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("flower");
        trie.insert("flow");
        trie.insert("flight");

        // Common path: f -> l (then splits to 'o' and 'i')
        System.out.println("LCP: " + trie.findLongestCommonPrefix()); // Output: "fl"
    }
}
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord = false;
}

