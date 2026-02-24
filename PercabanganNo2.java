package percabanganno2;
import java.util.Scanner;

public class PercabanganNo2{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        char sisi1, sisi2, sisi3;
        System.out.print("Masukkan sisi 1: ");
        sisi1=input.next().charAt(0);
        
        System.out.print("Masukkan sisi 2: ");
        sisi2=input.next().charAt(0);
        
        System.out.print("Masukkan sisi 3: ");
        sisi3=input.next().charAt(0);
        
        if(sisi1 == sisi2 && sisi2 == sisi3){
            System.out.println("\nTermasuk kubus");
        }
        else{
            System.out.println("\nTidak termasuk kubus");
        }
        
    }
}
