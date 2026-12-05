import java.util.Scanner;

public class Paridad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba un numero entero:");
        int numero = sc.nextInt();

        if (numero == 0){
            System.out.println("El numero es cero");
        }else {
            if (numero % 2 == 0) {
                System.out.println("El numero es par");
            } else {
                System.out.println("El numero es impar");
            }
        }

        sc.close();
    }

}
