class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> found = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char curr = board[i][j];
                if(curr == '.') continue;
                if (!found.add(curr + "found in row " + i)) {
                    return false;
                }
                else if (!found.add(curr + "found in col " + j)) {
                    return false;
                }
                else if (!found.add(curr + "found in row " + i/3 + "and col " + j / 3)) {
                    return false;
                }
            }
        }

        return true;
    }
}