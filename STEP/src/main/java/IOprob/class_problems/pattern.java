import java.util.Scanner;
public class pattern{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int i,j;
        for(i=1;i<=num;i++){
            for(j=1;j<=i;j++){
                System.out.print("*");
            }
        System.out.print("\n");
        }
        sc.close();
    }
}