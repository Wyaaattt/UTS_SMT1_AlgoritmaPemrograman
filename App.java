import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean again = true;

        while (again) {
            ShowMenu();
            int choice = ReadInt(input, "Pilihan Anda No (1-5): ");
            switch (choice) {
                case 1 -> Factorial(input);
                case 2 -> PositiveNegative(input);
                case 3 -> PowerResult(input);
                case 4 -> EvenOdd(input);
                case 5 -> System.out.println("Keluar dari program");
                default -> System.out.println("Pilihan tidak valid");
            }
            again = choice != 5 && TryAgain(input);
            System.out.println();
        }
        input.close();
    }

    static boolean TryAgain(Scanner input) {
        System.out.print("Ingin mencoba lagi? [Y/N]: ");
        String answer = input.next();
        while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")) {
            System.out.print("Masukkan Y atau N: ");
            answer = input.next();
        }
        return answer.equalsIgnoreCase("Y");
    }

    static void ShowMenu() {
        System.out.println("=".repeat(44));
        System.out.println("Menu Pilihan");
        System.out.println("=".repeat(44));
        System.out.println("1. Nilai Faktorial dari sebuah bilangan");
        System.out.println("2. Positif dan Negatif dari sebuah bilangan");
        System.out.println("3. Hasil Pangkat");
        System.out.println("4. Tabel Genap dan Ganjil");
        System.out.println("5. Keluar");
        System.out.println("=".repeat(44));
    }

    static void Factorial(Scanner input) {
        int n = ReadInt(input, "Masukkan bilangan: ");
        while (n < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif");
            n = ReadInt(input, "Masukkan bilangan: ");
        }
        try {
            long result = 1;
            for (int i = 2; i <= n; i++)
                result = Math.multiplyExact(result, i);
            System.out.println("Nilai Faktorial " + n + " adalah " + result);

        } catch (ArithmeticException e) {
            System.out.println("Terlalu besar, melebihi batas long (maks 20!)");
        }
        System.out.println();

    }

    static int ReadInt(Scanner in, String prompt) {
        System.out.print(prompt);
        while (!in.hasNextInt()) {
            in.next();
            System.out.print("Harus angka. " + prompt);
        }
        return in.nextInt();
    }

    static void PositiveNegative(Scanner input) {
        int number = ReadInt(input, "Masukkan bilangan: ");
        if (number > 0) {
            System.out.print("Bilangan yang diinput adalah Bilangan Positif");
        } else if (number < 0) {
            System.out.print("Bilangan yang diinput adalah Bilangan Negatif");
        } else {
            System.out.print("Bukan bilangan positif ataupun negatif");
        }
        System.out.println();

    }

    static void PowerResult(Scanner input) {
        long number = ReadInt(input, "Masukkan bilangan: ");
        long result = 1;
        try {
            for (int i = 1; i <= 10; i++) {
                result = Math.multiplyExact(result, number);
                System.out.println(number + " pangkat " + i + " adalah " + result);
            }
        } catch (ArithmeticException e) {
            System.out.println("Berhenti: hasil melebihi batas long");
        }
        System.out.println();

    }

    static void EvenOdd(Scanner input) {
        int limit = ReadInt(input, "Sampai Berapa: ");
        System.out.print("Genap: ");
        for (int i = 2; i <= limit; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println();
        System.out.print("Ganjil: ");
        for (int i = 1; i <= limit; i++) {
            if (i % 2 == 1) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

}