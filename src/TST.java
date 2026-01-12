/**
 * The {@code TST} class encodes a ternary search trie for use with LZW
 compression.
 *
 * @author Zach Blick
 * @Credit: Robert Sedgewick
 *
 * @Date: Written lovingly in 2024 for Adventures in Algorithms at Menlo School in
Atherton, CA.
 */
public class TST {
    public static final int EMPTY = -1;
    private Node root;
    /**
     * Each Node contains its own charater, as well as references to its three
     children.
     * If this Node's character is the terminus of a coded word, it will also
     contain
     * the relevant code.
     */
    private class Node {
        Node left, mid, right;
        char c;
        boolean endWord;
    }
    /**
     * Recursively inserts the given word-code pair into the TST.
     * @param s The word to insert.
     * @param endWord The code for the given word.
     */
    public void insert(String s, boolean endWord) {
        root = insert(s, root, endWord, 0);
    }
    public Node insert(String s, Node n, boolean endWord, int depth) {
        char current = s.charAt(depth);
        if(n == null) {
            n = new Node();
            n.c = current;
        }
        if (current < n.c)
            n.left = insert(s, n.left, endWord, depth);
        else if (current > n.c)
            n.right = insert(s, n.right, endWord, depth);
        else if (depth < s.length() - 1) {
            n.mid = insert(s, n.mid, endWord, depth + 1);
        }
        else n.endWord = endWord;
        return n;
    }
    public String getLongestPrefix(String s) {
        return getLongestPrefix(s, 0);
    }
    /**
     * Returns the longest prefix in the TST that matches the given substring of s
     starting at index start.
     * @param s The target word, from which the substring is constructed.
     * @param start The starting index of the substring.
     * @return a String of all characters that match the given substring.
     * If no characters match, the empty String is returned.
     */
    public String getLongestPrefix(String s, int start) {
        return prefix(s, root, start, "");
    }
    private String prefix(String s, Node n, int depth, String prefix) {
        if (n == null) return prefix;
        char current = s.charAt(depth);
        if (current < n.c)
            return prefix(s, n.left, depth, prefix);
        else if (current > n.c)
            return prefix(s, n.right, depth, prefix);
        else if (depth < s.length() - 1)
            return prefix(s, n.mid, depth + 1, prefix + current);
        else return prefix + current;
    }

    public void disableWord(String s) {
        disableWord(s, root, 0);
    }

    // Given a word, goes through the whole tst to mark the word as not being a word anymore to prevent duplicates
    public void disableWord(String s, Node node, int depth) {
        if (node == null)
            return;
        char current = s.charAt(depth);

        // Traverse TST
        if (current < node.c)
            disableWord(s, node.left, depth);
        else if (current > node.c)
            disableWord(s, node.right, depth);
        else if (depth < s.length() - 1)
            disableWord(s, node.mid, depth + 1);
        else
            node.endWord = false;
    }



    /**
     * Looks up the given String in the TST, returning the code associated with the
     word.
     * @param s The target String
     * @return the correcponding code. If no code is associated, or if the target
    word is not
     * present, EMPTY is returned.
     */
    public boolean lookup(String s) {
        return lookup(s, root, 0);
    }
    public boolean lookup(String s, Node n, int depth) {
        if (n == null) return false;
        char current = s.charAt(depth);
        if (current < n.c)
            return lookup(s, n.left, depth);
        else if (current > n.c)
            return lookup(s, n.right, depth);
        else if (depth < s.length() - 1)
            return lookup(s, n.mid, depth + 1);
        else return n.endWord;
    }
    /**
     * Recursively prints the TST (using a preorder traversal).
     */
    public void print() {
        printTST(root, "");
    }
    private void printTST(Node n, String s) {
        if (n == null) {
            return;
        }
// If this node ends a word, print it out!
        s += n.c;
        if (n.endWord != false) System.out.println(s);
        printTST(n.left, s);
        printTST(n.mid, s);
        printTST(n.right, s);
    }
}
