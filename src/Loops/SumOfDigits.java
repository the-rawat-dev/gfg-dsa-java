package Loops;

// print sum of digit of a number

public class SumOfDigits {
    public static void main(String[] args) {
        int num = 34567;
        int sum = 0;
        while(num!=0){
            sum += num%10;
            num /= 10;
        }
        System.out.println(sum);
    }
}
