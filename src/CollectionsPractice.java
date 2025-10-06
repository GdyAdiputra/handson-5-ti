import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Arrays;

public class CollectionsPractice {
    public static void main(String[] args) {
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        int[] array = new int[3];
        ArrayList<Integer> list = new ArrayList<>();

        array[0] = 10;
        array[1] = 20;
        array[2] = 30;

        Collections.addAll(list, 10, 20, 30, 40, 50);

        System.out.println("Array length: " + array.length);
        System.out.println("ArrayList size: " + list.size());
        System.out.println("Perbedaan: Array memiliki ukuran tetap, sedangkan ArrayList dinamis.");

        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList();
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(4.5);
        System.out.println("Raw List: " + rawList);

        ArrayList<String> listString = new ArrayList<>();
        Collections.addAll(listString, "Alice", "Bob");
        System.out.println("List String: " + listString);

        ArrayList<Double> listDouble = new ArrayList<>();
        Collections.addAll(listDouble, 3.14, 2.71);
        System.out.println("List Double: " + listDouble);

        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        Collections.addAll(daftarMahasiswa, "Alice", "Bob", "Charlie", "Diana", "Eva");
        daftarMahasiswa.add(2, "Frank");

        System.out.println("Daftar Mahasiswa: " + daftarMahasiswa);
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Apakah ada 'Charlie'? " + daftarMahasiswa.contains("Charlie"));
        System.out.println("Index 'Diana': " + daftarMahasiswa.indexOf("Diana"));
        System.out.println("Ukuran: " + daftarMahasiswa.size());

        daftarMahasiswa.set(1, "Bobby");
        System.out.println("Setelah update: " + daftarMahasiswa);

        daftarMahasiswa.remove(3);
        daftarMahasiswa.remove("Eva");
        System.out.println("Setelah beberapa dihapus: " + daftarMahasiswa);

        daftarMahasiswa.clear();
        System.out.println("Daftar dikosongkan. Kosong? " + daftarMahasiswa.isEmpty());

        System.out.println("\n=== ITERASI ARRAYLIST ===");
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.println("For loop:");
        for (int j = 0; j < angka.size(); j++) System.out.print(angka.get(j) + " ");
        System.out.println();

        System.out.println("Enhanced for loop:");
        for (int n : angka) System.out.print(n + " ");
        System.out.println();

        System.out.println("While loop:");
        int i = 0;
        while (i < angka.size()) System.out.print(angka.get(i++) + " ");
        System.out.println();

        System.out.println("Iterator:");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();

        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Alice", "A001", "Informatika"});
        dataMahasiswa.add(new String[]{"Bob", "A002", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Charlie", "A003", "Teknik Komputer"});

        System.out.println("Nama\tNIM\t\tJurusan");
        for (String[] mhs : dataMahasiswa)
            System.out.println(mhs[0] + "\t" + mhs[1] + "\t" + mhs[2]);

        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");
        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));

        numbers.add(22);
        System.out.println("22 muncul sebanyak: " + Collections.frequency(numbers, 22));

        System.out.println("\n=== SEARCHING DAN SORTING ===");
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        Collections.sort(buah);
        System.out.println("Buah terurut: " + buah);
        System.out.println("Binary search 'Mangga': " + Collections.binarySearch(buah, "Mangga"));
        System.out.println("Linear search 'Jeruk': " + linearSearch(buah, "Jeruk"));

        System.out.println("\n=== ARRAYLIST 2D ===");
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        matrix2D.add(new ArrayList<>(Collections.singletonList(1)));
        matrix2D.add(new ArrayList<>(Arrays.asList(2, 3)));
        matrix2D.add(new ArrayList<>(Arrays.asList(4, 5, 6)));
        printMatrix2D(matrix2D);

        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Java Basics", "John Doe", "2021", "tersedia"});
        daftarBuku.add(new String[]{"Python 101", "Jane Smith", "2020", "tersedia"});
        daftarBuku.add(new String[]{"C++ Mastery", "Alan Turing", "2019", "dipinjam"});
        daftarBuku.add(new String[]{"Data Science", "Grace Hopper", "2022", "tersedia"});
        daftarBuku.add(new String[]{"AI Revolution", "Elon Musk", "2023", "tersedia"});

        pinjamBuku(daftarBuku, "Java Basics");
        kembalikanBuku(daftarBuku, "C++ Mastery");

        System.out.println("Daftar Buku Tersedia:");
        for (String[] buku : daftarBuku)
            if (buku[3].equals("tersedia"))
                System.out.println("- " + buku[0] + " (" + buku[1] + ")");

        System.out.println("\n=== PERFORMANCE COMPARISON ===");
        int[] arr = new int[100000];
        ArrayList<Integer> arrList = new ArrayList<>();

        for (int k = 0; k < arr.length; k++) {
            arr[k] = k;
            arrList.add(k);
        }

        long start = System.nanoTime();
        int val1 = arr[50000];
        long end = System.nanoTime();
        System.out.println("Akses array: " + (end - start) + " ns");

        start = System.nanoTime();
        int val2 = arrList.get(50000);
        end = System.nanoTime();
        System.out.println("Akses ArrayList: " + (end - start) + " ns");
    }

    // ===== HELPER METHODS =====
    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).equalsIgnoreCase(target))
                return i;
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (int val : row)
                System.out.print(val + "\t");
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku)
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("tersedia")) {
                buku[3] = "dipinjam";
                return true;
            }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku)
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("dipinjam")) {
                buku[3] = "tersedia";
                return true;
            }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku)
            if (buku[0].equalsIgnoreCase(judul))
                return buku;
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0.0;
        double total = 0;
        for (int v : values) total += v;
        return total / values.size();
    }
}
