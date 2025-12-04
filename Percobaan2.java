import java.util.Scanner;

public class Percobaan2 {
  static int hitungPangkat(int x, int y) {
    if (y == 0) {
      return (1);
    } else {
      return (x * hitungPangkat(x, y - 1));
    }
  }

  static int hitungPangkatCetak(int x, int y) {
    System.out.print(x);
    if (y == 0) {
      System.out.print("x1 = ");
      return 1;
    } else {
      System.out.print("x");
      return x * hitungPangkatCetak(x, y - 1);
    }
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int bilangan, pangkat;

    System.out.print("Bilangan yang dihitung: ");
    bilangan = input.nextInt();
    System.out.print("Pangkat: ");
    pangkat = input.nextInt();

    System.out.println(hitungPangkat(bilangan, pangkat));
    System.out.println(hitungPangkatCetak(bilangan, pangkat));

    input.close();
  }
}