import java.util.*;

public class KnapsackDroneLevel4 {

    public static void main(String[] args) {

        int W = 15; // kapasitas maksimum

        // Data item 
        String[] nama = {
                "Kamera Thermal Resolusi Tinggi",
                "Sensor Gas Beracun",
                "Modul AI Deteksi Rintangan",
                "Baterai Cadangan Daya Tinggi"
        };

        int[] berat = {4, 3, 5, 4};
        int[] nilai = {10, 7, 13, 9};

        int n = berat.length;

        int[][] dp = new int[n + 1][W + 1];


        // proses
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (berat[i - 1] <= w) {
                    dp[i][w] = Math.max(
                            dp[i - 1][w],
                            dp[i - 1][w - berat[i - 1]] + nilai[i - 1]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }


        int maxNilai = dp[n][W];
        System.out.println("=================================");
        System.out.println("NILAI MAKSIMUM : " + maxNilai);


        int w = W;
        int totalBerat = 0;
        List<Integer> itemTerpilih = new ArrayList<>();

        for (int i = n; i > 0 && maxNilai > 0; i--) {
            if (maxNilai != dp[i - 1][w]) {
                itemTerpilih.add(i - 1);
                maxNilai -= nilai[i - 1];
                w -= berat[i - 1];
                totalBerat += berat[i - 1];
            }
        }


        System.out.println("TOTAL BERAT   : " + totalBerat + " kg");
        System.out.println("\nITEM TERPILIH :");

        Collections.reverse(itemTerpilih);

        for (int i : itemTerpilih) {
            System.out.println("- " + nama[i] + " (Berat: " + berat[i] + " kg, Nilai: " + nilai[i] + ")");
        }

        System.out.println("=================================");
    }
}
