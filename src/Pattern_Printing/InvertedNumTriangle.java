package Pattern_Printing;
import java.util.Scanner;

public class InvertedNumTriangle {
    public static void main(String args[]){
        System.out.println("Inverted number triangle printing");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number up to which you want to print : ");
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n+1-i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
