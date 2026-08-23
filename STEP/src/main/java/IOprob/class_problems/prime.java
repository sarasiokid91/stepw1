import java.util.Scanner;
public class prime{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number ");
        int number = sc.nextInt();
        boolean isPrime = true;
        for(int i=2;i<number;i++){
            if(number%i==0){
            isPrime=false;
            break;
        }
    }
    if(isPrime==true)
        System.out.println("it is prime");
    else
        System.out.println("it is not prime");
    sc.close();
}
}
