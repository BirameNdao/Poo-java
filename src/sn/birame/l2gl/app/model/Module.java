package sn.birame.l2gl.app.model;

public class Module {

    private String code_;
    private String libelle_;
    private Double coefficient_;

    public Module(String code, String libelle, double coefficient){
        if (code.isBlank()) {
        throw new IllegalArgumentException("Le code ne peut pas être vide");
        }
        this.code_= code;

        if (libelle.isBlank()) {
        throw new IllegalArgumentException("Libelle ne peut pas être vide");
        }
        this.libelle_ = libelle;

        if (coefficient < 0) {
        throw new IllegalArgumentException("Le coefficient ne peut pas être negatifs");
        }
        this.coefficient_ = coefficient;

    }

    // getters coefficient
    public Double getCoefficient() {
        return this.coefficient_;
    }
    @Override
    public String toString() {
        return "Module{code=" + code_ + ", libelle=" + libelle_ + ", coefficient=" + coefficient_ + "}";
    }
    public String getLibelle() {
        return this.libelle_;
    }

    public void afficherModule(){
        System.out.println("code: "+ code_ + " Libelle: "+ libelle_ +" coefficient : "+ coefficient_);
    }
    
    // Constructeur surchargé :
    public Module(String code, String libelle){
        this.code_ = code;
        this.libelle_ = libelle;
        this.coefficient_ = 1.0;
    }
}