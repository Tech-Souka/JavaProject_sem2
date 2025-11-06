import java.util.Scanner;
public class App {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
            System.out.println("What is Your umur eh?");
            int umur = input.nextInt();

            if (umur >= 18) {
                System.out.println("Nice! now you can go to jail :).");
            } else if(umur >=12 && umur <=18) {
                System.out.println("You're mid");
            } else if(umur >=5 || umur <12) {
                System.out.println("You are a kiddo");
            }
            else {
                System.out.println("Don't worry, you can still do crime");
            }

            System.out.println("Are you present? (true/false)");
            boolean ispresent = true;
            ispresent = input.nextBoolean();
            if (ispresent) {
                System.out.println("Good, you are present");
            } else {
                System.out.println("You are absent");
        
            
        }
    }
}