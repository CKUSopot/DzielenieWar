import java.util.Scanner;

/**
 * 13. Wzorując się na przykładzie 5 spróbuj przerobić program z przykładu 1 tak aby
 * wykorzystywał operator warunkowy, zamiast instrukcji if(). Program nazwij
 * DzielenieWar.java Za pomocą komentarza wieloliniowego skomentuj działanie
 * programu tuż przed nazwą klasy określającą nazwę pliku.
 */

public class DzielenieWar {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Wprowadź dzielną: ");
        float dzielna = input.nextFloat();
        System.out.print("Wprowadź dzielnik: ");
        float dzielnik = input.nextFloat();

// Metoda String.format() w Javie służy do tworzenia sformatowanych ciągów znaków (Stringów) na podstawie szablonu i podanych argumentów.
        String wynik = (dzielnik != 0)
                ? String.format("Wynik dzielenia: %f / %f = %f", dzielna, dzielnik, dzielna / dzielnik)
                : "Nie można dzielić przez 0";

//        String wynik = (dzielnik != 0)
//                ? "Wynik dzielenia: " + dzielna + " / " + dzielnik + " = " + (dzielna / dzielnik)
//                : "Nie można dzielić przez 0";

        System.out.println(wynik);
    }
}