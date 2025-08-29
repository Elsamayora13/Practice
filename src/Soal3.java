import java.util.Scanner;
import java.util.Random;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = sc.nextLine();

        
        int awal = random.nextInt(kalimat.length() - 1); 
        int akhir = awal + 1 + random.nextInt(kalimat.length() - awal);
        String kunci = kalimat.substring(awal, akhir);

        System.out.print("Apa substring dari indeks " + awal + " hingga " + (akhir - 1) + "?");
        String jawaban = sc.nextLine();

        if (jawaban.equals(kunci)){
            System.out.println("\u2714 Benar! Keren, kamu jago string!");
        }else{
            System.out.println("\u2718 Kurang tepat. Jawaban yang benar: " + kunci);
        }

    }
}
