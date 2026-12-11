package Pertemuan_02;
import  java.util.Scanner; 
public class bajoy {
    public static void main(String[] args) {
        //Rumus L = 0.5 x ALAS x SEGITIGA

        double luas,alas,segitiga;

        Scanner input = new Scanner(System.in);
        System.out.println("MASKOIN ALAS");       
        alas = input.nextDouble();

        System.out.println("MASUUKN SGITAGA : ");
        segitiga = input.nextDouble();

        luas = 0.5 * alas * segitiga;
        System.out.println("Hasil : " + luas);

        input.close();

    }
    
}
