package ma.ensaa;

public class CompteDecouvert extends Etat {
    @Override
    public boolean deposer(Compte compte, double montant) {
        if(montant<0)
            throw new ArithmeticException("montant doit etre positive");
        compte.setSolde(compte.getSolde() + montant);
        return true;
    }

    @Override
    public boolean retirer(Compte compte, double montant) {
        if(montant<0)
            throw new ArithmeticException("montant doit etre positive");
        compte.setSolde(compte.getSolde() - montant);
        return true;
    }
}
