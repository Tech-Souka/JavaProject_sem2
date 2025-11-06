import java.util.Scanner;
public class operator4 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
         
        System.out.println("Apa cuaca sekarang? (waktu/cuaca)");

        String waktu = input.nextLine();
        String cuaca = input.nextLine();
          
        boolean malam = waktu.equals("malam");
        boolean hujan = cuaca.equals("hujan");

         if (malam || hujan) {
             System.out.println("Angkat jemuran");
         } else {
             System.out.println("Biarkan jemuran");
            
         }
    }
}
