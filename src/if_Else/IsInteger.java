package if_Else;

import java.util.Scanner;

public class IsInteger {
    public static void main(String[] args) {
        double num;
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        num = sc.nextDouble();
        int decimalValue = (int)num;
        if(num - decimalValue == 0){
            System.out.println("is an integer");
        }
        else{
            System.out.println("Not an Integer");
        }

    }
}
