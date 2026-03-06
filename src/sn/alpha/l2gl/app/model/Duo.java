package sn.alpha.l2gl.app.model;

import java.util.Objects;


public final class Duo<A, B> {

    private final A a;
    private final B b;

    public Duo(A a, B b) {
        if (a == null) {
            throw new IllegalArgumentException("Le premier élément du Duo ne peut pas être null.");
        }
        if (b == null) {
            throw new IllegalArgumentException("Le second élément du Duo ne peut pas être null.");
        }
        this.a = a;
        this.b = b;
    }

    public A getA() {
        return a;
    }

    public B getB() {
        return b;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Duo)) return false;
        Duo<?, ?> autre = (Duo<?, ?>) obj;
        return Objects.equals(a, autre.a) && Objects.equals(b, autre.b);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }

    @Override
    public String toString() {
        return "Duo(" + a + ", " + b + ")";
    }
}
