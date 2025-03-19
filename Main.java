import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah karyawan: ");
        int jumlahKaryawan = scanner.nextInt();
        scanner.nextLine(); 

        String[][] daftarKaryawan = new String[jumlahKaryawan][6];

        for (int i = 0; i < jumlahKaryawan; i++) {
            System.out.println("\nData Karyawan ke-" + (i + 1));

            System.out.print("Masukkan ID Karyawan: ");
            daftarKaryawan[i][0] = scanner.nextLine();

            System.out.print("Masukkan Nama Karyawan: ");
            daftarKaryawan[i][1] = scanner.nextLine();

            System.out.print("Masukkan Shift (pagi/siang/malam): ");
            String shift = scanner.nextLine().toLowerCase();
            if (shift.equals("pagi") || shift.equals("siang") || shift.equals("malam")) {
                daftarKaryawan[i][2] = shift;
            } else {
                System.out.println("Shift tidak valid! Data akan dikosongkan.");
                daftarKaryawan[i][2] = "-";
            }

            System.out.print("Masukkan Total Jam Kerja dalam Seminggu: ");
            int jamKerja = scanner.nextInt();
            scanner.nextLine();

            if (jamKerja < 0 || jamKerja > 80) {
                System.out.println("Jam kerja tidak masuk akal! Data akan dikosongkan.");
                daftarKaryawan[i][3] = "-";
            } else {
                daftarKaryawan[i][3] = String.valueOf(jamKerja);
            }

            System.out.print("Masukkan Jumlah Hari Absen: ");
            int hariAbsen = scanner.nextInt();
            scanner.nextLine();

            if (hariAbsen < 0 || hariAbsen > 7) {
                System.out.println("Jumlah hari absen tidak masuk akal! Data akan dikosongkan.");
                daftarKaryawan[i][4] = "-";
            } else {
                daftarKaryawan[i][4] = String.valueOf(hariAbsen);
            }

            double tarifPerJam = shift.equals("pagi") ? 50000 : shift.equals("siang") ? 55000 : shift.equals("malam") ? 60000 : 0;
            double totalGaji = (jamKerja >= 0 && tarifPerJam > 0) ? jamKerja * tarifPerJam : 0;

            if (jamKerja > 40) {
                totalGaji += (jamKerja - 40) * tarifPerJam * 1.5;
            } else if (jamKerja < 30 && jamKerja > 0) {
                totalGaji *= 0.9;
            }

            if (hariAbsen >= 0) {
                totalGaji -= hariAbsen * 100000;
            }

            daftarKaryawan[i][5] = totalGaji > 0 ? "Rp" + String.format("%,.2f", totalGaji) : "-";
        }

        System.out.println("\nLaporan Gaji Karyawan:");
        System.out.println("ID\tNama\tShift\tJam Kerja\tAbsen\tTotal Gaji");
        System.out.println("===========================================================");

        for (int i = 0; i < jumlahKaryawan; i++) {
            System.out.println(
                daftarKaryawan[i][0] + "\t" +
                daftarKaryawan[i][1] + "\t" +
                daftarKaryawan[i][2] + "\t" +
                daftarKaryawan[i][3] + "\t\t" +
                daftarKaryawan[i][4] + "\t" +
                daftarKaryawan[i][5]
            );
        }

        scanner.close();
    }
}
