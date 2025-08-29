import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Masukkan bilangan a: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan b: ");
        int b = input.nextInt();

        System.out.print("Masukkan bilangan c: ");
        int c = input.nextInt();

        System.out.print("Masukkan bilangan d: ");
        int d = input.nextInt();

        //jadi pointer
        int max = a;
        int min = a;

        
        if (b > max){
            max = b;
        } 
        if (b < min) {
            min = b;
        }
        
        if (c > max){
            max = c;
        } 
        if (c < min){
             min = c;
        }

        
        if (d > max){
            max = d;
        } 
        if (d < min){
            min = d;
        } 

        
        System.out.println("Nilai terbesar adalah " + max);
        System.out.println("Nilai terkecil adalah " + min);

        
    }
}
