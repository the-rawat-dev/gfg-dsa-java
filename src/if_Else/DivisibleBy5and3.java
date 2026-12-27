package if_Else;

/*
take positive integer input and check
1. if number is divisible by 5
2. if number is divisible by 3
3. if number is divisible by 5 and 3 both
4. if number is not divisible by 5 or 3

 */

import java.util.Scanner;

public class DivisibleBy5and3 {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        num=sc.nextInt();
        if(num%5==0 && num%3==0){
            System.out.println("Number is divisible by both 3 and 5");
        }
        else if(num%5==0){
            System.out.println("Number is divisible by 5");
        }
        else if(num%3==0){
            System.out.println("Number is divisible by 3");
        }
        else {
            System.out.println("Number is not divisible by both");
        }


    }
}
