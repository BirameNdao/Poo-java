package sn.birame.l2gl.app.model;

public class Note {

    private Etudiant etudiant_;
    private Module module_;
    private double valeur_;

    // constructeur
    public Note(Etudiant e, Module m, double valeur){
        if (e != null) {
            this.etudiant_ = e;
        }else {
            throw new IllegalArgumentException("L'étudiant ne peut pas être vide ");
        }
        if (m != null) {
            this.module_ = m;
        }else {
            throw new IllegalArgumentException("Le module ne peut pas être vide ");
        }
        if (0 <= valeur && valeur <= 20) {
            this.valeur_ = valeur;
        }else {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20 ");
        }
    }

    // getters
    public Etudiant getEtudiant() {
        return this.etudiant_;
    }

    public Module getModule() {
        return this.module_;
    }

    public double getValeur() {
        return this.valeur_;
    }

    // setters valeur
    public void setValeur(double valeur) {
        if (0 <= valeur && valeur <= 20) {
            this.valeur_ = valeur;
        }else {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20 ");
        }
    }

    public void afficherNote(){
        System.out.println("Etudiant: "+ etudiant_.getNom() + " Module: "+ module_.getLibelle() +" Note : "+ valeur_);
    }

    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant_.getNom()+ ", module=" + module_.getLibelle() +
        ", valeur=" + valeur_ + "}";
    }
    public double points(){
        return this.valeur_ * this.module_.getCoefficient();
    }

    public void afficherPoints(){
        System.out.println("Etudiant: "+ etudiant_.getNom() + " Module: "+ module_.getLibelle() +" Points : "+ points());
    }
}