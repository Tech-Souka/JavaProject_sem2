import java.util.Scanner;
public class practice1 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Nombor anda: ");
    int number = input.nextInt();

    if (number > 0) {
        System.out.println("Positive");
    }else if (number == 0) {
        System.out.println("Zero");
    }
    else{
        System.out.println("Negative");
    }
}
}
