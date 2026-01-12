import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class Boggle {
    public static String[] findWords(char[][] board, String[] dictionary) {
        boolean[][] visited = new boolean[board.length][board[0].length];

        // Words that will be returned
        ArrayList<String> goodWords = new ArrayList<>();

        // Insert the whole dictionary into the trie for constant time lookups
        TST dictionaryTST = new TST();
        for (String word : dictionary) {
            dictionaryTST.insert(word, true);
        }

        // Perform dfs on every square of the board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, "", dictionaryTST, goodWords, visited);
            }
        }

        // Convert the list into a sorted array of strings, then return the array.
        String[] sol = new String[goodWords.size()];
        goodWords.toArray(sol);
        Arrays.sort(sol);
        return sol;
    }
    
    public static void dfs(char[][] board, int i, int j, String currentPrefix, TST dictionary, ArrayList<String> goodWords, boolean[][] visited) {
        // Check for out of bounds
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
            return;
        }

        // Don't want to visit the same square multiple times
        if (visited[i][j] == true) {
            return;
        }

        // Add the new letter to the string
        String newPrefix = currentPrefix + board[i][j];

        // If there are no prefixes that match the current word, there is no need to keep going
        if (!dictionary.getLongestPrefix(newPrefix).equals(newPrefix)) {
            return;
        }

        // If the word exists in the dictionary, add the word and remove its word classifier so that there will be no duplicates
        // Also make sure not to return because you can have an example like car and cart
        if (dictionary.lookup(newPrefix)) {
            goodWords.add(newPrefix);
            dictionary.disableWord(newPrefix);
        }

        // Mark the square as visited
        visited[i][j] = true;

        // Recursive step
        dfs(board, i - 1, j, newPrefix, dictionary, goodWords, visited);
        dfs(board, i + 1, j, newPrefix, dictionary, goodWords, visited);
        dfs(board, i, j - 1, newPrefix, dictionary, goodWords, visited);
        dfs(board, i, j + 1, newPrefix, dictionary, goodWords, visited);

        // Mark this square as not visited
        visited[i][j] = false;
    }
}
