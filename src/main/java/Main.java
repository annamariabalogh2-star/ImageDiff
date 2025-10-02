import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(new File("input.txt"))) {

            // Első sor: R = sorok száma, C = oszlopok száma
            int R = sc.nextInt();
            int C = sc.nextInt();

            int[][] first = new int[R][C];
            int[][] second = new int[R][C];

            // Első kép/mátrix beolvasása
            for (int i = 0; i < R; i++) {
                for (int j = 0; j < C; j++) {
                    first[i][j] = sc.nextInt();
                }
            }

            // Második kép/mátrix beolvasása
            for (int i = 0; i < R; i++) {
                for (int j = 0; j < C; j++) {
                    second[i][j] = sc.nextInt();
                }
            }

            // Ha teljesen azonosak
            if (equalsAll(first, second, R, C)) {
                System.out.println("-1 -1 -1 -1");
                return;
            }

            // első eltérő sor
            int x1 = findFirstDifferentRow(first, second, R, C);
            // utolsó eltérő sor
            int x2 = findLastDifferentRow(first, second, R, C);
            // első eltérő oszlop
            int y1 = findFirstDifferentCol(first, second, R, C);
            // utolsó eltérő oszlop
            int y2 = findLastDifferentCol(first, second, R, C);

            // 1-alapú indexeléssel kiírjuk
            System.out.println((x1 + 1) + " " + (y1 + 1) + " " + (x2 + 1) + " " + (y2 + 1));

        } catch (FileNotFoundException e) {
            System.out.println("Hiányzik az input.txt a projekt gyökerében!");
        }
    }

    // Ellenőrzi, hogy teljesen egyformák-e
    private static boolean equalsAll(int[][] a, int[][] b, int R, int C) {
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (a[i][j] != b[i][j]) return false;
            }
        }
        return true;
    }

    private static boolean equalRow(int[][] a, int[][] b, int r, int C) {
        for (int j = 0; j < C; j++) {
            if (a[r][j] != b[r][j]) return false;
        }
        return true;
    }

    private static boolean equalCol(int[][] a, int[][] b, int c, int R) {
        for (int i = 0; i < R; i++) {
            if (a[i][c] != b[i][c]) return false;
        }
        return true;
    }

    private static int findFirstDifferentRow(int[][] a, int[][] b, int R, int C) {
        for (int r = 0; r < R; r++) {
            if (!equalRow(a, b, r, C)) return r;
        }
        return 0;
    }

    private static int findLastDifferentRow(int[][] a, int[][] b, int R, int C) {
        for (int r = R - 1; r >= 0; r--) {
            if (!equalRow(a, b, r, C)) return r;
        }
        return R - 1;
    }

    private static int findFirstDifferentCol(int[][] a, int[][] b, int R, int C) {
        for (int c = 0; c < C; c++) {
            if (!equalCol(a, b, c, R)) return c;
        }
        return 0;
    }

    private static int findLastDifferentCol(int[][] a, int[][] b, int R, int C) {
        for (int c = C - 1; c >= 0; c--) {
            if (!equalCol(a, b, c, R)) return c;
        }
        return C - 1;
    }
}