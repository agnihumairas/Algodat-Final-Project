package algodat.oop;

/**
 * Domain subclass representing an actor, preserved from the original Main.java.
 */
public class Aktor extends Entitas {
    public Aktor(Object nilai) {
        super(nilai);
    }

    public void beraksi() {
        System.out.println(this.nilai + " sedang beraksi di depan kamera");
    }
}
