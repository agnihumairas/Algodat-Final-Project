package algodat.oop;

/**
 * Domain subclass representing a film, preserved from the original Main.java.
 */
public class Film extends Entitas {
    public Film(Object nilai) {
        super(nilai);
    }

    public void tonton() {
        System.out.println("Menonton film: " + this.nilai);
    }
}
