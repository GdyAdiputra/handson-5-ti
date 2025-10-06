import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {

        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1
        int[][] matrix = new int[3][4];
        int value = 1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = value++;
            }
        }

        System.out.println("Matriks 3x4:");
        displayMatrix(matrix);

        // Latihan 2
        String[][] board = new String[3][3];
        for (int i = 0; i < 3; i++) {
            Arrays.fill(board[i], ".");
        }
        board[0][0] = "X";
        board[1][1] = "X";
        board[2][2] = "X";
        board[0][2] = "O";
        board[1][0] = "O";
        board[2][1] = "O";

        System.out.println("\nPapan Tic-Tac-Toe:");
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");

        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];

        int num = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = num++;
            }
        }

        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + " (panjang " + jagged[i].length + "): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");

        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};

        int[][] sum = addMatrices(m1, m2);
        int[][] scaled = multiplyByScalar(m1, 2);

        System.out.println("Penjumlahan Matriks:");
        displayMatrix(sum);

        System.out.println("Perkalian Scalar 2:");
        displayMatrix(scaled);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        int[] sorted = sortArray(numbers);
        System.out.println("Sorted: " + Arrays.toString(sorted));

        int[] reversed = reverseArray(sorted);
        System.out.println("Reversed: " + Arrays.toString(reversed));

        int[] minMax = findMinMax(numbers);
        System.out.println("Min = " + minMax[0] + ", Max = " + minMax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");

        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Array asli: " + Arrays.toString(data));

        Arrays.sort(data);
        System.out.println("Setelah sort: " + Arrays.toString(data));

        int idx = Arrays.binarySearch(data, 8);
        System.out.println("Posisi 8: " + idx);

        Arrays.fill(data, 7);
        System.out.println("Setelah fill(7): " + Arrays.toString(data));

        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy dengan ukuran 10: " + Arrays.toString(copy));

        int[] compare = {7, 7, 7, 7, 7, 7};
        System.out.println("Arrays.equals(data, compare)? " + Arrays.equals(data, compare));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");

        int[][][] cube = new int[2][3][4];
        int val = 1;
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    cube[i][j][k] = val++;
                }
            }
        }

        for (int i = 0; i < cube.length; i++) {
            System.out.println("Matriks ke-" + (i + 1) + ":");
            for (int j = 0; j < cube[i].length; j++) {
                System.out.println(Arrays.toString(cube[i][j]));
            }
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};

        int[][] nilai = new int[namaMahasiswa.length][mataKuliah.length];
        fillRandomGrades(nilai, 60, 100);

        // Hitung rata-rata per mahasiswa dan mata kuliah
        double[] rataMahasiswa = new double[namaMahasiswa.length];
        for (int i = 0; i < nilai.length; i++) {
            rataMahasiswa[i] = calculateAverage(nilai[i]);
        }

        double[] rataMataKuliah = new double[mataKuliah.length];
        for (int j = 0; j < mataKuliah.length; j++) {
            int total = 0;
            for (int i = 0; i < nilai.length; i++) {
                total += nilai[i][j];
            }
            rataMataKuliah[j] = total / (double) namaMahasiswa.length;
        }

        // Cari mahasiswa dengan nilai tertinggi (berdasarkan rata-rata)
        int bestIndex = 0;
        for (int i = 1; i < rataMahasiswa.length; i++) {
            if (rataMahasiswa[i] > rataMahasiswa[bestIndex]) {
                bestIndex = i;
            }
        }

        // Print tabel nilai
        System.out.println("\nTABEL NILAI MAHASISWA:");
        System.out.print("Nama\t");
        for (String mk : mataKuliah) System.out.print(mk + "\t");
        System.out.println("Rata-rata");

        for (int i = 0; i < nilai.length; i++) {
            System.out.print(namaMahasiswa[i] + "\t");
            for (int n : nilai[i]) System.out.print(n + "\t");
            System.out.printf("%.2f\n", rataMahasiswa[i]);
        }

        System.out.println("\nMahasiswa terbaik: " + namaMahasiswa[bestIndex] + " (rata-rata " + String.format("%.2f", rataMahasiswa[bestIndex]) + ")");
        System.out.println("\nRata-rata per mata kuliah: " + Arrays.toString(rataMataKuliah));
    }

    // ===== HELPER METHODS =====

    static void displayMatrix(int[][] m) {
        for (int[] row : m) {
            System.out.println(Arrays.toString(row));
        }
    }

    static int[][] addMatrices(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    static int[][] multiplyByScalar(int[][] a, int scalar) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                result[i][j] = a[i][j] * scalar;
            }
        }
        return result;
    }

    static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int n : arr) {
            if (n < min) min = n;
            if (n > max) max = n;
        }
        return new int[]{min, max};
    }

    static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    static double calculateAverage(int[] arr) {
        int total = 0;
        for (int n : arr) total += n;
        return total / (double) arr.length;
    }
}
