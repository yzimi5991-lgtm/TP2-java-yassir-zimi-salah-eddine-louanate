public class Rectangle {
    private double Longueur;
    private double Largeur;

    public double getLongueur(){
        return this.Longueur;
    }
    public void setLongueur(double L){
        this.Longueur=L;
    }

    public double getLargeur(){
        return this.Largeur;
    }
    public void setLargeur(double L){
        this.Largeur=L;
    }

    public Rectangle(double longueur,double largeur){
        this.Largeur=largeur;
        this.Longueur=longueur;
    }
    public double perimetre(){
        return 2*(this.Longueur+this.Largeur);
    }
    public double Air(){
        return this.Largeur*this.Longueur;
    }
    public boolean EstCarre(){
        if (this.Longueur==this.Largeur){
            return true;
        }
        return false;
    }
    public void AfficherRectangle(){
        System.out.println("Les infos du Rectangle:");
        System.out.println("Longueur: "+this.Longueur);
        System.out.println("Largeur: "+this.Largeur);
        System.out.println("Périmètre: "+this.perimetre());
        System.out.println("Air: "+this.Air());
        if (this.EstCarre()){
            System.out.println("Le Rectangle est Carré");
        }else {
            System.out.println("Le Rectangle n'est pas Carré");
        }
    }
}
