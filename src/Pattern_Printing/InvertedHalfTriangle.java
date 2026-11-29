package Pattern_Printing;
import java.util.Scanner;

public class InvertedHalfTriangle {
    public static void main(String args[]){
        System.out.println("Inverted Star Triangle Printing");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n for Star-Triangle printing : ");
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n+1-i; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
