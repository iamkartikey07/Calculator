import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner evergreen = new Scanner(System.in) ;
        System.out.println("enter first operand");
        int F1 = evergreen.nextInt();
        System.out.println("enter second operand");
        int F2 = evergreen.nextInt();
        System.out.println("enter the operator");
        String op = evergreen.next();
        int output = 0;
        switch(op){
            case "+" :
                output = F1+F2;
                break;
            case "-" :
                output = F1-F2;
                break;
            case "*" :
                output = F1*F2;
                break;
            case "/" :
                output = F1/F2;
                break;
            case "%" :
                output = F1%F2;
                break;
            default :
                System.out.println("Please enter valid operator !");
        }
        System.out.println(output);
    }
}