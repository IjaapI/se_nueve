
package semana.pkg9p;

public interface Volador {
    
        void volar();

    default void despegar() {
        System.out.println("El objeto esta despegando...");
    }
    
}
