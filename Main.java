import java.util.*;

// Parent Class
class Mahasiswa {
    String nim;
    String nama;
    int nilai;

    public void inputData(Scanner sc) {
        System.out.print("NIM   : ");
        nim = sc.nextLine();
        System.out.print("Nama  : ");
        nama = sc.nextLine();
        System.out.print("Nilai : ");
        nilai = sc.nextInt();
        sc.nextLine(); // buang newline
    }
}

// Child Class (Inheritance)
class NilaiMahasiswa extends Mahasiswa {

    public String getGrade() {
        if (nilai >= 80 && nilai <= 100) return "A";
        else if (nilai >= 70) return "B";
        else if (nilai >= 60) return "C";
        else if (nilai >= 50) return "D";
        else if (nilai >= 0) return "E";
        else return "Input nilai anda salah";
    }

    public String getKeterangan() {
        if (nilai >= 60 && nilai <= 100) return "Lulus";
        else if (nilai >= 0 && nilai < 60) return "Tidak Lulus";
        else return "-";
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah Mahasiswa: ");
        int n = sc.nextInt();
        sc.nextLine();

        NilaiMahasiswa[] mhs = new NilaiMahasiswa[n];

        int totalNilai = 0;
        int lulus = 0, tidakLulus = 0;

        int countA = 0, countB = 0, countC = 0, countD = 0, countE = 0;

        String namaA = "", namaB = "", namaC = "", namaD = "", namaE = "";
        String namaLulus = "", namaTidakLulus = "";

        // INPUT DATA
        for (int i = 0; i < n; i++) {
            System.out.println("\nData Mahasiswa ke-" + (i + 1));
            mhs[i] = new NilaiMahasiswa();
            mhs[i].inputData(sc);

            totalNilai += mhs[i].nilai;

            String grade = mhs[i].getGrade();

            // Hitung grade
            switch (grade) {
                case "A": countA++; namaA += mhs[i].nama + ", "; break;
                case "B": countB++; namaB += mhs[i].nama + ", "; break;
                case "C": countC++; namaC += mhs[i].nama + ", "; break;
                case "D": countD++; namaD += mhs[i].nama + ", "; break;
                case "E": countE++; namaE += mhs[i].nama + ", "; break;
            }

            // Lulus / tidak
            if (mhs[i].nilai >= 60 && mhs[i].nilai <= 100) {
                lulus++;
                namaLulus += mhs[i].nama + ", ";
            } else if (mhs[i].nilai >= 0) {
                tidakLulus++;
                namaTidakLulus += mhs[i].nama + ", ";
            }
        }

        // OUTPUT DATA
        System.out.println("\n===== HASIL =====");

        for (int i = 0; i < n; i++) {
            System.out.println("NIM   : " + mhs[i].nim);
            System.out.println("Nama  : " + mhs[i].nama);
            System.out.println("Nilai : " + mhs[i].nilai);
            System.out.println("Grade : " + mhs[i].getGrade());
            System.out.println("=========================");
        }

        double rata = (double) totalNilai / n;

        // STATISTIK
        System.out.println("\nJumlah Mahasiswa: " + n);
        System.out.println("Jumlah Lulus: " + lulus + " (" + namaLulus + ")");
        System.out.println("Jumlah Tidak Lulus: " + tidakLulus + " (" + namaTidakLulus + ")");

        System.out.println("Jumlah Grade A: " + countA + " (" + namaA + ")");
        System.out.println("Jumlah Grade B: " + countB + " (" + namaB + ")");
        System.out.println("Jumlah Grade C: " + countC + " (" + namaC + ")");
        System.out.println("Jumlah Grade D: " + countD + " (" + namaD + ")");
        System.out.println("Jumlah Grade E: " + countE + " (" + namaE + ")");

        System.out.println("Rata-rata nilai: " + rata);
    }
}