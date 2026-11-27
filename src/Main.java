import java.util.Scanner;
import java.util.Random;

public class Main {
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();
    static int skor = 0;
    static int benar = 0;
    static int salah = 0;

    static int buatAngka(int batas) {
        return random.nextInt(batas) + 1;
    }

    static void tampilkanStatus(int level) {
        System.out.println("\n======================");
        System.out.println("LEVEL: " + level);
        System.out.println("SKOR: " + skor);
        System.out.println("BENAR: " + benar);
        System.out.println("SALAH: " + salah);
        System.out.println("======================");
    }

    static int hitungJawaban(int a, int b, int operasi) {
        switch (operasi) {
            case 1:
                return a + b;
            case 2:
                return a - b;
            case 3:
                return a * b;
            default:
                return a / b;
        }
    }

    static String namaOperasi(int operasi) {
        switch (operasi) {
            case 1:
                return "+";
            case 2:
                return "-";
            case 3:
                return "*";
            default:
                return "/";
        }
    }

    static void mulaiGame() {
        skor = 0;
        benar = 0;
        salah = 0;

        int totalSoal = 10;

        for (int i = 1; i <= totalSoal; i++) {
            int level = ((i - 1) / 3) + 1;
            int batas = level * 10;

            int a = buatAngka(batas);
            int b = buatAngka(batas);

            int operasi = random.nextInt(4) + 1;

            if (operasi == 4) {
                a = a * b;
            }

            int hasil = hitungJawaban(a, b, operasi);

            tampilkanStatus(level);

            System.out.println("SOAL " + i);
            System.out.println(
                a + " " + namaOperasi(operasi) + " " + b + " = ?"
            );

            System.out.print("Jawaban: ");
            int jawab = input.nextInt();

            if (jawab == hasil) {
                System.out.println("BENAR! +10 POIN");
                skor += 10;
                benar++;
            } else {
                System.out.println("SALAH!");
                System.out.println("Jawaban benar: " + hasil);
                salah++;
            }
        }

        System.out.println("\n======================");
        System.out.println("      HASIL AKHIR");
        System.out.println("======================");
        System.out.println("Total skor: " + skor);
        System.out.println("Jawaban benar: " + benar);
        System.out.println("Jawaban salah: " + salah);

        if (skor >= 90) {
            System.out.println("GELAR: MATH GENIUS!");
        } else if (skor >= 70) {
            System.out.println("GELAR: SMART PLAYER!");
        } else {
            System.out.println("GELAR: KEEP PRACTICING!");
        }
    }

    public static void main(String[] args) {
        int menu;

        do {
            System.out.println("\nMATH SPEED CHALLENGE");
            System.out.println("1. Mulai");
            System.out.println("2. Petunjuk");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");

            menu = input.nextInt();

            switch (menu) {
                case 1:
                    mulaiGame();
                    break;
                case 2:
                    System.out.println("Jawab 10 soal matematika.");
                    System.out.println("Setiap jawaban benar +10 poin.");
                    System.out.println("Soal akan semakin sulit.");
                    break;
                case 3:
                    System.out.println("Game selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (menu != 3);

        input.close();
    }
}
