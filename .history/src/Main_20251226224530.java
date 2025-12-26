import java.util.Scanner;

public class SecretCodeValidator {

    // Method untuk mengecek apakah kode valid
    public static boolean isValidCode(String s) {
        int countG = 0;
        int countC = 0;

        // Hitung jumlah G dan C
        for (char ch : s.toCharArray()) {
            if (ch == 'G') {
                countG++;
            } else if (ch == 'C') {
                countC++;
            }
        }

        // Syarat 1: jumlah G harus sama dengan C
        if (countG != countC) {
            return false;
        }

        // Syarat 2: tidak boleh mengandung "DGD"
        if (s.contains("DGD")) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();
        scanner.nextLine(); // membersihkan newline

        for (int i = 0; i < t; i++) {
            String s = scanner.nextLine();

            if (isValidCode(s)) {
                System.out.println("VALID");
            } else {
                System.out.println("TIDAK VALID");
            }
        }

        scanner.close();
    }
}
