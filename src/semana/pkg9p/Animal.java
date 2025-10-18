
package semana.pkg9p;

public abstract class Animal {

    String nombre;

    Animal(String nombre) {
        this.nombre = nombre;
    }
    
    abstract void hacerSonido();

    void dormir() {
        System.out.println(nombre + " esta durmiendo...");
    }
    
}

class Pajaro extends Animal implements Volador {

    Pajaro(String nombre) {
        super(nombre);
    }


    @Override
    void hacerSonido() {
        System.out.println(nombre + " dice: Pio pio!");
    }

    // Implementa el método abstracto de la interfaz
    @Override
    public void volar() {
        System.out.println(nombre + " esta volando por el cielo...");
    }
}