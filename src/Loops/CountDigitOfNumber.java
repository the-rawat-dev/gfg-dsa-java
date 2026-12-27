package Loops;

import java.util.Scanner;

// count digits of a number
public class CountDigitOfNumber {
    public static void main(String[] args) {
        int number;
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();
        if(number == 0) number = 1;
        int count = 0;
        while(number!=0){
            count++;
            number/=10;
        }
        System.out.println("Number of digits : "+count);

    }
}
