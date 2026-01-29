import java.util.Scanner;
public class calculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("simple calculator");

        System.out.print("enter the first number");
        int a=sc.nextInt();
        System.out.print("enter the second number");
        int b=sc.nextInt();

        System.out.println("addition:"+ (a+b));
        System.out.println("substraction: "+ (a-b));
        System.out.println("multiplication:"+ (a*b));

        if(b!=0){
            System.out.println("division:"+(a/b));
        }else{
            System.out.println("division:cannot divide by zero");
        }
        sc.close();

    }
}
