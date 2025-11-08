package EjercicioN1;

public class Triangulo extends Figura{
    public double base;
    public double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    public double getBase() {
        return base;
    }
    public double getAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return base * altura/ 2;
    }

    public void mostrarDatos() {
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + calcularArea());
        super.mostrarDetalles();
    }

}
