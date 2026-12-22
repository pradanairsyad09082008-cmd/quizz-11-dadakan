import java.util.Scanner;

public class quizrafie {
    static Scanner input = new Scanner(System.in);


    static String[] nama = {
        "Toyota Avanza",
        "Honda Brio",
        "Honda Beat",
        "Yamaha R15",
        "Kawasaki Ninja"
    };

    static String[] jenis = {
        "Mobil", "Mobil", "Motor", "Motor", "Motor"
    };

    static String[] info = {
        "7 kursi", "5 kursi", "Matic", "Sport", "Sport"
    };

    static int[] harga = {
        350000, 300000, 80000, 150000, 200000
    };

    static int[] unit = {3, 0, 5, 2, 2};

    static String[] kondisi = {
        "Baik", "Baik", "Baik", "Rusak", "Baik"
    };

  
    static final int TAMBAHAN_MOBIL = 50000;
    static final int TAMBAHAN_SPORT = 25000;
    static final double DISKON = 0.10;


    static int berhasil = 0;
    static int gagal = 0;
    static int pendapatan = 0;

    
    static void tampilkanDaftar() {
        System.out.println("\n--- DAFTAR KENDARAAN ---");

        System.out.printf("%-4s %-18s %-8s %-10s %-12s %-6s %-10s\n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");

        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-4d %-18s %-8s %-10s %-12d %-6d %-10s\n",
                    i + 1, nama[i], jenis[i], info[i],
                    harga[i], unit[i], kondisi[i]);
        }
    }


    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;

        if (hari >= 5) {
            total = total - (int)(total * DISKON);
        }

        return total;
    }

    
    static int hitungBiaya(int harga, int hari, int tambahan) {
        int total = (harga + tambahan) * hari;

        if (hari >= 5) {
            total = total - (int)(total * DISKON);
        } return total;
    }

    
    static String cekSyarat(int indeks, int hari) {

        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }

        if (!kondisi[indeks].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }

        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }

        return "OK";
    }

    
    static void sewaKendaraan() {

        System.out.print("\nNama pelanggan: ");
        String pelanggan = input.next();

        System.out.print("Nomor kendaraan: ");
        int nomor = input.nextInt();
        System.out.print("Lama sewa (hari): ");
        int hari = input.nextInt();
         System.out.println("\n--- HASIL TRANSAKSI ---");
        System.out.println("Pelanggan : " + pelanggan);
       if (nomor < 1 || nomor > 5) {
            gagal++;

            System.out.println("Kendaraan : Tidak ditemukan");
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : Nomor kendaraan tidak valid");

            return;
        }

        int indeks = nomor - 1;

        System.out.println("Kendaraan : " + nama[indeks]
                + " (" + jenis[indeks] + ", " + info[indeks] + ")");

        String hasil = cekSyarat(indeks, hari);

        if (hasil.equals("OK")) {

            int tambahan = 0;

            if (jenis[indeks].equals("Mobil") && info[indeks].equals("7 kursi")) {
                tambahan = TAMBAHAN_MOBIL;
            } else if (jenis[indeks].equals("Motor") && info[indeks].equals("Sport")) {
                tambahan = TAMBAHAN_SPORT;
            }

            int total;

            if (tambahan > 0) {
                total = hitungBiaya(harga[indeks], hari, tambahan);
            } else {
                total = hitungBiaya(harga[indeks], hari);
            }

            unit[indeks]--;
            pendapatan += total;
            berhasil++;

            System.out.println("Status    : BERHASIL");
            System.out.println("Total     : Rp" + total);
            System.out.println("Sisa unit : " + unit[indeks]);

        } else {

            gagal++;

            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : " + hasil);
        }
    }
    static void tampilkanRekap() {
        System.out.println("\n--- REKAP TRANSAKSI ---");
        System.out.println("Transaksi berhasil : " + berhasil);
        System.out.println("Transaksi gagal    : " + gagal);
        System.out.println("Total pendapatan   : Rp" + pendapatan);
    }
    public static void main(String[] args) {

        System.out.print("Nama petugas: ");
        String petugas = input.next();

        int pilihan;

        do {
            System.out.println("\n--- RENTAL KENDARAAN (Petugas: " + petugas + ") ---");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    tampilkanDaftar();
                    break;

                case 2:
                    sewaKendaraan();
                    break;

                case 3:
                    tampilkanRekap();
                    break;

                case 0:
                    System.out.println("\nSelesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }
}