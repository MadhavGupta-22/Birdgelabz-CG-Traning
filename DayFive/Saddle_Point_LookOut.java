import java.util.*;

public class Saddle_Point_LookOut {
    public static void main(String[] args) {
        int[][] mat = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };

        int num = 0, ind = 0;

        for(int i = 0; i<mat[0].length; i++){
            for(int j = 0; j<mat.length; j++){
                if(mat[j][i]>num){
                    num = mat[j][i];
                    ind = j;
                }
            }
            if(chk(mat, ind, num))System.out.printf("Saadle Point : %d at row : %d and colunm : %d%n", num, ind, i);
        }

    }
    public static boolean chk(int[][] mat, int row, int tar){
        for(int i = 0; i<mat[0].length; i++){
            if(mat[row][i]<tar)return false;
        }
        return true;
    }
}
