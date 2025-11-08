package EjercicioN1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner idk =new Scanner(System.in);
        System.out.println("Ingrese la base del triangulo: ");
        double base=idk.nextDouble();
        System.out.println("Ingrese la altura del triangulo: ");
        double altura=idk.nextDouble();
        Figura triangulo =new Triangulo(base, altura);
        triangulo.mostrarDetalles();
        System.out.println("Ingrese la base del rectangulo: ");
        base = idk.nextDouble();
        System.out.println("Ingrese la altura del rectangulo: ");
        altura = idk.nextDouble();
        Figura rectangulo =new Rectangulo(base,altura);
        rectangulo.mostrarDetalles();

        idk.close();


    }
}