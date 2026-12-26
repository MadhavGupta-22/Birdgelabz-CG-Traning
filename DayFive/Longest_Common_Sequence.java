import java.util.*;

public class Longest_Common_Sequence {
    public static void main(String[] args) {
        int[] array = {2,5,1,8,5,9,3,6,4,7,23,45,67,32,45,33};

        int max = 0;
        int curr = 1;

        Arrays.sort(array);
        int i = 0;

        while(i<array.length-1){
            while(array[i]==array[i+1]-1){
                curr++;
                i++;
            }
            max = Math.max(curr, max);
            i++;
            
        }
        System.out.print(max);
    }
}