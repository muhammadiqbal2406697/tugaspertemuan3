package percabanganno3;
import java.util.Scanner;

public class PercabanganNo3{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int jamMasuk, jamKeluar, lamaKerja;
               
        System.out.print("Masukkan jam masuk: ");
        jamMasuk=input.nextInt();
        
        System.out.print("Masukkan jam keluar: ");
        jamKeluar=input.nextInt();
        
        if(jamKeluar >= jamMasuk){
            lamaKerja = jamKeluar - jamMasuk;
        }else{
            lamaKerja = (12-jamMasuk)+jamKeluar;
        }
        System.out.println("\nLama Bekerja " + lamaKerja + " jam");
    }
}