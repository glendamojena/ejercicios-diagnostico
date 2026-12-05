import java.util.Scanner;

public class Arreglo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double [] numeros = new double[10];

        System.out.println("Escriba 10 numeros:");
        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextDouble();
        }

        double menor = numeros[0];
        double mayor = numeros[0];
        double suma = 0;

        for (double numero : numeros) {
            if (numero < menor) {
                menor = numero;
            }
            if (numero > mayor) {
                mayor = numero;
            }
            suma += numero;
        }

        double promedio = suma / numeros.length;

        System.out.println("El menor es " + menor);
        System.out.println("El mayor es " + mayor);
        System.out.println("El promedio es " + promedio);

        sc.close();
    }
}
