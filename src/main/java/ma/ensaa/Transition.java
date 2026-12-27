package ma.ensaa;

import java.util.function.Predicate;

public class Transition {
    private Class<? extends Etat> from;
    private Class<? extends Etat> to;
    private Predicate<Compte> p;

    public Transition(Class<? extends Etat> from, Class<? extends Etat> to , Predicate<Compte> p) {
        this.from = from;
        this.to = to;
        this.p = p;
    }

    public Class<? extends Etat> getFrom() {
        return this.from;
    }

    public Class<? extends Etat> getTo() {
        return this.to;
    }

    public Predicate<Compte> getP() {
        return this.p;
    }
    public void setFrom(Class<? extends Etat> from) {
        this.from=from;
    }

    public void setTo(Class<? extends Etat> to) {
        this.to=to;
    }

    public void setP(Predicate<Compte> p) {
        this.p=p;
    }
}
