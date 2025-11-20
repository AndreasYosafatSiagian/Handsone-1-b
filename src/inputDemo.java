import java.util.Scanner;

public class inputDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.print("Masukan nama anda : ");
        String nama = scanner.nextLine();

        System.out.print("Masukan umur anda : ");
        int umur = scanner.nextInt();
        System.out.println("Halo " + nama + ", umur anda: " + umur + " tahun.");

    }
}