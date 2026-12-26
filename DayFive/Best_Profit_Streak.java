import java.util.*;

public class Best_Profit_Streak {
    public static void main(String[] args) {
        int[] profits = {-2, 1, -3, 4, -1, 2, 1, -5};

        int max = 0;
        int current = 0;

        for(int i = 0; i<profits.length; i++){
            if(profits[i]<0)max = Math.max(max, current);
            current += profits[i];
            current = current<0?0:current;
        }
        System.out.print(max);
    }
}