import java.util.Scanner;
public class scanner {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the first num :");
        int a=sc.nextInt();
        System.out.println("Enter the second num :");
        int b=sc.nextInt();
        System.out.println("enter operater (+,-,*,/");
        char op=sc.next().charAt(0);
        switch(op){
            case '+':
            System.out.println(a+b);
            break;
            case '-':
            System.out.println(a-b);
            break;
            case '*':
            System.out.println(a*b);
            break;
            case '/':
            System.out.println(a/b);
            break;
        }



        
    }
    
}
