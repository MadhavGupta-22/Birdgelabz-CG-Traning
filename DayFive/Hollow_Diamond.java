import java.util.*;

public class Hollow_Diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int half = sc.nextInt();
        int wid = -1;
        int side = half;

        side--;
        for(int i = 0; i<side; i++)System.out.print(" ");
        System.out.println("*");

        while(half-->1){
            side--;
            for(int i = 0; i<side; i++){
                System.out.print(" ");
            }
            System.out.print("*");
            wid+=2;
            for(int i = 0; i<wid; i++){
                System.out.print(" ");
            }
            System.out.println("*");
        }
        while(wid>1){
            side++;
            for(int i = 0; i<side; i++){
                System.out.print(" ");
            }
            System.out.print("*");
            wid-=2;
            for(int i = 0; i<wid; i++){
                System.out.print(" ");
            }
            System.out.println("*");
        }
        side++;
        for(int i = 0; i<side; i++)System.out.print(" ");
        System.out.println("*");


    }
}