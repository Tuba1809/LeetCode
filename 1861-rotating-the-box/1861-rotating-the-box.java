class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {

        int m = boxGrid.length;
        int n = boxGrid[0].length;

        // Step 1: Apply gravity to every row
        for (int i = 0; i < m; i++) {

            int write = n - 1;

            for (int j = n - 1; j >= 0; j--) {

                if (boxGrid[i][j] == '*') {
                    // Obstacle: stones cannot cross it
                    write = j - 1;
                }

                else if (boxGrid[i][j] == '#') {

                    // Move stone to the rightmost available position
                    boxGrid[i][write] = '#';

                    if (write != j) {
                        boxGrid[i][j] = '.';
                    }

                    write--;
                }
            }
        }

        // Step 2: Rotate the box 90 degrees clockwise
        char[][] rotated = new char[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                rotated[j][m - 1 - i] = boxGrid[i][j];
            }
        }

        return rotated;
    }
}
