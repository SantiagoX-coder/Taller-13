package EjercicioN3;

public abstract class Animal {
    public default void comer() {   // ERROR
        System.out.println("El animal está comiendo");
    }
}
