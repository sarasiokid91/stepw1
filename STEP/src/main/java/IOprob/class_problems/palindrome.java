import java.util.Scanner;
public class palindrome{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int orignum;
        orignum=num;
        int i,j,digit;
        int reversednum=0;
        while(num!=0){
            digit=num%10;
            reversednum=reversednum*10+digit;
            num /= 10;
        }
        if(reversednum==orignum)
            System.out.println("it's a palindrome");
        else
            System.out.println("it's not a palindrome");
        sc.close();
    }
}