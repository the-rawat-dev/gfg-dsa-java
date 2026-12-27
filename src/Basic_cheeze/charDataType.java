package Basic_cheeze;

public class charDataType {
    public static void main(String[] args) {
        char nikita = 's';
        System.out.println(nikita);
        char prakhar = 'e';
        System.out.println(prakhar);
        // wants integer value of prakhar
        int x = prakhar; //implicit typecasting
        int y = (int)nikita; //explicit typecasting
        System.out.println(x);
        System.out.println(y);
        System.out.println((int)prakhar);
        char aparna = 'M';
        System.out.println(aparna+0);


    }
}
