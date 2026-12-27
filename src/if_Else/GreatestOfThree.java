package if_Else;

import java.util.Scanner;

/*
Take 3 positive integers input and print the greatest of them.
 */
public class GreatestOfThree {
    public static void main(String[] args) {

        int num1, num2, num3;

        System.out.print("Enter three numbers: ");

        Scanner sc = new Scanner(System.in);

        num1 = sc.nextInt();
        num2 = sc.nextInt();
        num3 = sc.nextInt();

        if (num1 >= num2) {
            if (num1 >= num3) {
                System.out.println(num1);
            } else {
                System.out.println(num3);
            }
        } else {
            if (num2 >= num3) {
                System.out.println(num2);
            } else {
                System.out.println(num3);
            }
        }

        sc.close();
    }
}