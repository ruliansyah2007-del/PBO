package Pertemuan_03.quiz;

import java.util.Scanner;

public class quiz1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        double a = input.nextDouble();
        System.out.print("Masukkan bilangan kedua: ");
        double b = input.nextDouble();

        if (a > b) {
            System.out.println(a + " adalah bilangan terbesar");
        } else if (b > a) {
            System.out.println(b + " adalah bilangan terbesar");
        } else {
            System.out.println("Kedua bilangan sama besar");
        }

        input.close();
    }
}