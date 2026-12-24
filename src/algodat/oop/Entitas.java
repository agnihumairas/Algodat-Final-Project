package algodat.oop;

import java.util.Objects;

/**
 * Base domain entity preserved from the original repository.
 * Wraps a value with null-safe equality and string representation.
 */
public class Entitas {
    protected Object nilai;

    public Entitas(Object nilai) {
        this.nilai = nilai;
    }

    public Object getNilai() {
        return nilai;
    }

    public void setNilai(Object nilai) {
        this.nilai = nilai;
    }

    @Override
    public String toString() {
        return String.valueOf(this.nilai);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entitas lain)) {
            return false;
        }
        return Objects.equals(this.nilai, lain.nilai);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.nilai);
    }
}
