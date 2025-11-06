import java.util.Scanner;
public class operator3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Markah anda: ");
        int markah = input.nextInt();

        if (markah >0 && markah <100){
            System.out.println("Markah sah");
        }else{
            System.out.println("Markah tidak sah");
        }
    }
}
