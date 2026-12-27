package ma.ensaa;

public class Compte {
    private double solde ;
    private Etat etat;
    private final EtatTransitionManager manager ;

    public Compte(EtatTransitionManager manager){
        this.manager = manager;
        this.solde=0;
        this.etat = new CompteNormal();
    }

    public void setEtat(Etat etat){
        this.etat = etat;
    }

    public Etat getEtat(){
        return this.etat;
    }

    public String getEtatName(){
        return this.etat.getClass().getSimpleName();
    }

    public void setSolde(double solde){
        this.solde = solde;
    }

    public double getSolde(){
        return this.solde;
    }

    public void deposer(double montant){
        if(etat.deposer(this,montant)){
            try{
                manager.check(this);
            }catch(Exception _) {}
        }
    }

    public void retirer(double montant){
        if(etat.retirer(this,montant)){
            try{
                manager.check(this);
            }catch(Exception _) {}
        }
    }
}
