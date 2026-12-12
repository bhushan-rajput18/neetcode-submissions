class Solution {
    public boolean isValidSudoku(char[][] board) {

        // 1. Checking all rows
        for(int i = 0; i < 9; i++) {

            HashSet<Character> set = new HashSet<>();

            for(int j = 0; j < 9; j++) {

                char num = board[i][j];

                if(num == '.') {
                    continue;
                }

                if(set.contains(num)) {
                    return false;
                }

                set.add(num);
            }
        }

        // 2. Checking all columns
        for(int j = 0; j < 9; j++) {

            HashSet<Character> set = new HashSet<>();

            for(int i = 0; i < 9; i++) {

                char num = board[i][j];

                if(num == '.') {
                    continue;
                }

                if(set.contains(num)) {
                    return false;
                }

                set.add(num);
            }
        }

        // 3. Checking all 3x3 boxes
        for(int row = 0; row < 9; row += 3) {

            for(int col = 0; col < 9; col += 3) {

                HashSet<Character> set = new HashSet<>();

                for(int i = row; i < row + 3; i++) {

                    for(int j = col; j < col + 3; j++) {

                        char num = board[i][j];

                        if(num == '.') {
                            continue;
                        }

                        if(set.contains(num)) {
                            return false;
                        }

                        set.add(num);
                    }
                }
            }
        }

        return true;
    }
}