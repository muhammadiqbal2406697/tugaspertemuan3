package percabanganno1;
import java.util.Scanner;

public class PercabanganNo1{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        char huruf1, huruf2, huruf3;
        
        System.out.print("Masukkan huruf pertama: ");
        huruf1=input.next().charAt(0);
        
        System.out.print("Masukkan huruf kedua: ");
        huruf2=input.next().charAt(0);
        
        System.out.print("Masukkan huruf ketiga: ");
        huruf3=input.next().charAt(0);
        
        boolean huruf1Konsonan = !(huruf1=='a' || huruf1=='i' || huruf1=='u' || huruf1=='e' || huruf1=='o');
        boolean huruf2Vokal = (huruf2=='a' || huruf2=='i' || huruf2=='u' || huruf2=='e' || huruf2=='o');
        boolean huruf3Konsonan = !(huruf3=='a' || huruf3=='i' || huruf3=='u' || huruf3=='e' || huruf3=='o');
        
        if(huruf1Konsonan && huruf2Vokal && huruf3Konsonan){
            System.out.println("\nkarakter memiliki urutan konsonan-vokal-konsonan");
        }
        else{
            System.out.println("\nKarakter tidak memiliki urutan yang benar");
        }
    }
}