import java.util.Scanner;
public class scanner {
public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number:");
        int a = sc.nextInt();

        System.out.println("Enter Second Number:");
        int b = sc.nextInt();
        
        System.out.println("Choose Operator:  (+, -, /, %)");
        char op = sc.next().charAt(0);
        switch (op) {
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
            default:
                break;
        }

    }
}