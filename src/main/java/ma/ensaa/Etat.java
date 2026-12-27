package ma.ensaa;

public abstract class Etat {

    public abstract boolean deposer(Compte compte , double montant);
    public abstract boolean retirer(Compte compte , double montant);
}
