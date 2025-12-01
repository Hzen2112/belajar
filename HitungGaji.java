import java.util.Scanner;

public class HitungGaji {
    public static void main(String[] args) {
        // Scanner input
        Scanner input = new Scanner(System.in);

        // Ini Array Gaji sesuai soal (Golongan A, B, C)
        long[] arrayGaji = {5000000, 6500000, 9500000};
        
        // Ini Array Persen Lembur (30, 32, 34, 36, 38)
        int[] arrayPersen = {30, 32, 34, 36, 38};

        // Variabel 
        String golongan;
        int jamLembur;
        long gajiPokok = 0;
        int persenDiambil = 0;
        long uangLembur = 0;
        long totalGaji = 0;

        System.out.println("PROGRAM HITUNG GAJI (JAVA)");
        
        // Minta input golongan
        System.out.print("Masukkan Golongan (A/B/C) : ");
        golongan = input.next();

        // Cek inputan user pakai IF ELSE biasa
        // equalsIgnoreCase biar huruf kecil 'a' tetap terbaca
        if (golongan.equalsIgnoreCase("A")) {
            gajiPokok = arrayGaji[0]; // Ambil array index 0
        }
        else if (golongan.equalsIgnoreCase("B")) {
            gajiPokok = arrayGaji[1]; // Ambil array index 1
        }
        else if (golongan.equalsIgnoreCase("C")) {
            gajiPokok = arrayGaji[2]; // Ambil array index 2
        }
        else {
            System.out.println("Salah masukkan golongan!");
            System.exit(0); // Program berhenti paksa
        }

        //  input jam lembur
        System.out.print("Lama Lembur (Jam)         : ");
        jamLembur = input.nextInt();

        // Logika IF untuk menentukan persen dari arrayPersen
        if (jamLembur == 1) {
            persenDiambil = arrayPersen[0]; // 30%
        }
        else if (jamLembur == 2) {
            persenDiambil = arrayPersen[1]; // 32%
        }
        else if (jamLembur == 3) {
            persenDiambil = arrayPersen[2]; // 34%
        }
        else if (jamLembur == 4) {
            persenDiambil = arrayPersen[3]; // 36%
        }
        else if (jamLembur >= 5) {
            persenDiambil = arrayPersen[4]; // 38%
        }
        else {
            persenDiambil = 0; // Kalau input 0 jam
        }

        // hitungan 
        uangLembur = gajiPokok * persenDiambil / 100;
        
        // Totalin semua
        totalGaji = gajiPokok + uangLembur;

        // Tampilin hasil 
        System.out.println("");
        System.out.println("--- HASIL PERHITUNGAN ---");
        System.out.println("Gaji Pokok      : Rp " + gajiPokok);
        System.out.println("Persen Lembur   : " + persenDiambil + "%");
        System.out.println("Uang Lembur     : Rp " + uangLembur);
        System.out.println("Total Gaji      : Rp " + totalGaji);
    }
}