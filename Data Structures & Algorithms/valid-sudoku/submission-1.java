class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            Set<Character> unique = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue;
                }

                if(!unique.add(board[i][j])){
                    return false;
				}
            }
        }

        for (int i = 0; i < 9; i++) {
            Set<Character> unique = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[j][i] == '.') {
                    continue;
                }

                if(!unique.add(board[j][i])){
                    return false;
				}
            }
        }

        for (int square = 0; square < 9; square++) {
            Set<Character> unique = new HashSet<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int row = (square / 3) * 3 + i;
                    int col = (square % 3) * 3 + j;
                    if (board[row][col] == '.')
                        continue;
                    if (!unique.add(board[row][col]))
                        return false;
                }
            }
        }

        return true;
    }
}