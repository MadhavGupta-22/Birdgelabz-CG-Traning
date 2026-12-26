import java.util.*;
public class Spiral_Traversal {
    public static void main(String[] args) {
        int[][] mat = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };
        int row = mat.length;
        int col = mat[0].length;
        int strow = 0, stcol = 0;
        while (strow < row && stcol < col) {
            for (int i = stcol; i < col; i++) {
                System.out.print(mat[strow][i] + " ");
            }
            strow++;
            for (int i = strow; i < row; i++) {
                System.out.print(mat[i][col - 1] + " ");
            }
            col--;
            for (int i = col - 1; i >= stcol; i--) {
                System.out.print(mat[row - 1][i] + " ");
            }
            row--;
            for (int i = row - 1; i >= strow; i--) {
                System.out.print(mat[i][stcol] + " ");
            }
            stcol++;
        }
    }
}