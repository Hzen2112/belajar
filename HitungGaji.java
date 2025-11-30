 import java.util.Scanner;

public class HitungGaji {
    public static void main(String[] args) {
        // gol , jam lembur , gapok, peresenan lembur, gaji lembur, totalan gaji
        String golongan;
        int jamLembur;
        long gajiPokok;
        double persenLembur;
        double gajiLembur;
        double totalGaji;

      
        Scanner input = new Scanner(System.in);

        
        // input gol
        System.out.print("Masukkan Golongan (A/B/C): ");
        golongan = input.next().toUpperCase(); 

        // buat input jam lembur
        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();

        // logic gol 
        switch (golongan) {
            case "A":
                gajiPokok = 5000000;
                break;
            case "B":
                gajiPokok = 6500000;
                break;
            case "C":
                gajiPokok = 9500000;
                break;
            default:
                System.out.println("Error: Golongan tidak valid! Harap masukkan A, B, atau C.");
                input.close();
                return; 
        }

        // logic jam lembur
        if (jamLembur == 1) {
            persenLembur = 0.30;
        } else if (jamLembur == 2) {
            persenLembur = 0.32;
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36;
        } else if (jamLembur >= 5) {
            persenLembur = 0.38;
        } else {
            persenLembur = 0; // Jika 0 jam
        }

        // hitungan
        gajiLembur = gajiPokok * persenLembur;
        totalGaji = gajiPokok + gajiLembur;

        // output hasil
        System.out.println("\nPERHITUNGAN GAJI KARYAWAN ");
        System.out.println("Golongan Karyawan    : " + golongan);
        System.out.println("Gaji Pokok Karyawan  : " + gajiPokok);
        System.out.println("Jam Lembur Karyawan  : " + jamLembur + " Jam");
        System.out.println("Persentase Lembur    : " + persenLembur);
        System.out.println("Gaji Lembur Karyawan : " + gajiLembur);
        System.out.println("Total Gaji Karyawan  : " + totalGaji);

        // tutup scanner
        input.close();
    }
}