import java.util.Scanner;

public class Saludo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escriba su nombre:");
        String nombre = sc.nextLine();

        System.out.println("Escriba su edad:");
        int edad = sc.nextInt();

        System.out.println("Hola " + nombre + " tienes " + edad + " años");

        sc.close();
    }
}
