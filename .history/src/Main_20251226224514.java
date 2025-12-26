import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine(); // buang enter

        for (int i = 0; i < t; i++) {
            String input = sc.nextLine();

            // Membuat object SecretCode
            SecretCode secretCode = new SecretCode(input);

            // Menampilkan hasil
            if (secretCode.isValid()) {
                System.out.println("VALID");
            } else {
                System.out.println("TIDAK VALID");
            }
        }

        sc.close();
    }
}
