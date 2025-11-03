import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //meminta input angka dari pengguna
        System.out.print("Masukkan sebuah angka: ");
        int angka = input.nextInt();

        //menentukan ganjil atau genap
        if (angka % 2== 0) {
            System.out.println(angka + " itu angka genap twin.");
        } else {
            System.out.println(angka + " itu angka ganjil twin.");
        }
    }
}