// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Wybierz działanie:");
        System.out.println("1 - suma");
        System.out.println("2 - różnica");
        System.out.println("3 - iloczyn");
        System.out.println("4 - iloraz");
        System.out.print("Twój wybór: ");
        int wybor = scanner.nextInt();

        System.out.print("Podaj pierwszą liczbę: ");
        double a = scanner.nextDouble();

        System.out.print("Podaj drugą liczbę: ");
        double b = scanner.nextDouble();

        switch (wybor) {
            case 1:
                System.out.println("Wynik: " + (a + b));
                break;
            case 2:
                System.out.println("Wynik: " + (a - b));
                break;
            case 3:
                System.out.println("Wynik: " + (a * b));
                break;
            case 4:
                if (b != 0) {
                    System.out.println("Wynik: " + (a / b));
                } else {
                    System.out.println("Błąd: dzielenie przez zero!");
                }
                break;
            default:
                System.out.println("Niepoprawny wybór.");
        }
    }
  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}