import java.util.Locale;
import java.util.Scanner;

public class Vocales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char [] vocales = {'a','e','i','o','u','á','é','í','ó','ú'};

        System.out.println("Escriba una frase:");
        String frase = sc.nextLine();
        frase = frase.toLowerCase();

        int contador = 0;

        for (char vocal : vocales){
            for (int i = 0; i < frase.length(); i++) {
                if (frase.charAt(i) == vocal){
                    contador++;
                }
            }
        }

        System.out.println("La frase tiene " + contador + " vocales.");

        sc.close();
    }
}
