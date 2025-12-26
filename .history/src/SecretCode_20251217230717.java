public class SecretCode {

    private String code;

    // Constructor
    public SecretCode(String code) {
        this.code = code;
    }

    // Method untuk mengecek apakah kode valid
    public boolean isValid() {
        int countG = 0;
        int countC = 0;

        // Hitung jumlah G dan C
        for (int i = 0; i < code.length(); i++) {
            char ch = code.charAt(i);

            if (ch == 'G') {
                countG++;
            } else if (ch == 'C') {
                countC++;
            }
        }

        // Cek substring terlarang "DGD"
        boolean containsDGD = code.contains("DGD");

        // Kode valid jika memenuhi dua syarat
        return countG == countC && !containsDGD;
    }
}
