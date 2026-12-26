import java.util.*;

public class Pascal_Traingle {
    public static void main(String[] args) {
        ArrayList<Integer> lst = new ArrayList<>();
        
        System.out.println("Enter Row : ");
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        lst.add(1);
        System.out.println(lst);
        lst.add(1);
        System.out.println(lst);

        row -= 2;    
        while(row-->0){
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(1);
            for(int i = 0; i<lst.size()-1; i++){
                temp.add(lst.get(i)+lst.get(i+1));
            }
            temp.add(1);
            System.out.println(temp);
            lst = temp;
        }
    }
}