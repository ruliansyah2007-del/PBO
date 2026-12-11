package Pertemuan_02;
import java.util.Scanner;
public class LC2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double luas,alas,segitiga; 

        System.out.print("MASUKAN ALAS");
        alas = input.nextDouble();

        System.out.print("MASUKAN SEGITIGA");
        segitiga = input.nextDouble();

        luas = 0.5 * alas * segitiga;
        System.out.print("HASIL : " +luas);

        input.close();

       }
}