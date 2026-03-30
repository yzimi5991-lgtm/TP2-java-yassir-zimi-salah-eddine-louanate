public class Complexe {
    private double partieReelle;
    private double partieImaginaire;

    public Complexe(double partieReelle, double partieImaginaire){
        this.partieReelle=partieReelle;
        this.partieImaginaire=partieImaginaire;
    }

    public double getPartieReelle(){
        return this.partieReelle;
    }
    public void setPartieReelle(double partieReelle){
        this.partieReelle=partieReelle;
    }

    public double getPartieImaginaire(){
        return this.partieImaginaire;
    }
    public void setPartieImaginaire(double partieImaginaire){
        this.partieImaginaire=partieImaginaire;
    }

    public Complexe plus(Complexe autreComplexe) {
        double nouvelleReelle = this.partieReelle + autreComplexe.getPartieReelle();
        double nouvelleImaginaire = this.partieImaginaire + autreComplexe.getPartieImaginaire();

        return new Complexe(nouvelleReelle, nouvelleImaginaire);
    }

    // 5.b. Méthode pour soustraire deux nombres complexes
    public Complexe moins(Complexe autreComplexe) {
        double nouvelleReelle = this.partieReelle - autreComplexe.getPartieReelle();
        double nouvelleImaginaire = this.partieImaginaire - autreComplexe.getPartieImaginaire();

        return new Complexe(nouvelleReelle, nouvelleImaginaire);
    }

    // 5.c. Méthode pour afficher le nombre
    public void afficher() {
        if (this.partieImaginaire < 0) {
            System.out.println(this.partieReelle + " - " + (-this.partieImaginaire) + " * i");
        } else {
            System.out.println(this.partieReelle + " + " + this.partieImaginaire + " * i");
        }
    }
}
}
