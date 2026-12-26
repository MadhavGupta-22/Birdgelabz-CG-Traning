import java.util.*;

public class Grid_Row_Zero_Cleaner {
    public static void main(String[] args) {
        int[][] mat = { { 1, 2, 0, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 0, 14, 15, 16 } };

        HashSet<Integer> row = new HashSet<>();
        HashSet<Integer> col = new HashSet<>();

        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j<mat[0].length; j++){
                if(mat[i][j]==0){
                    row.add(i); col.add(j);
                }
            }
        }

        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j<mat[0].length; j++){
                if(row.contains(i) || col.contains(j)){
                    mat[i][j] = 0;
                }
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }

    }
}