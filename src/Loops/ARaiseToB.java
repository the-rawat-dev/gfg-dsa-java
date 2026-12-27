package Loops;

// a raise to the power b
public class ARaiseToB {
    public static void main(String[] args) {
        int base = 2;
        int exponent = 3;
        int result=1;
        while(exponent!=0){
            result*=base;
            exponent --;
        }
        System.out.println(result);
    }
}
