package if_Else;

import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        int num;
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();
        sc.close();
        if(num < 0){
            num = -num;
        }
        System.out.println("Absolute Value : "+num);
    }
}
