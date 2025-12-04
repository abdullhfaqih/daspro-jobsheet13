import java.util.Scanner;

public class Tugas {
  static int totalRekursif(int[] data, int n) {
    if (n == 0) {
      return 0;
    } else {
      return data[n - 1] + totalRekursif(data, n - 1);
    }
  }

  static int totalIteratif(int[] data, int n) {
    int total = 0;
    for (int i = 0; i < n; i++) {
      total += data[i];
    }
    return total;
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
    int N = input.nextInt();

    int[] angka = new int[N];
    for (int i = N - 1; i >= 0; i--) {
      System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
      angka[i] = input.nextInt();
    }

    int total = totalRekursif(angka, N); // bisa diganti dengan totalIteratif(angka, N)
    System.out.println("Total dari " + N + " angka yang dimasukkan adalah: " + total);

    input.close();
  }
}
