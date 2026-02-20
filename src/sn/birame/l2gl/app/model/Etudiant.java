package sn.birame.l2gl.app.model;

public class Etudiant{
private String matricule_;
private String nom_;

// constructeur principal
public Etudiant(String matricule, String nom) {

if (matricule == null || matricule.isBlank()){
throw new IllegalArgumentException("Le matricule ne peut pas être vide");
}
this.matricule_ = matricule;


if (nom == null || nom.isBlank()){
throw new IllegalArgumentException("Le nom ne peut pas être vide");
}
this.nom_ = nom;

}
// Constructeur surchargé
public Etudiant(String matricule) {
if (matricule == null || matricule.isBlank()){
throw new IllegalArgumentException("Le matricule ne peut pas être vide");
}
this.matricule_ = matricule;
this.nom_ = "Inconnu";
}

//this(matricule, "Inconnu");
// getters
public String getMMatricule(){
return this.matricule_;
}
public String getNom(){
return this.nom_;
}

    @Override
    public String toString() {
    return "Etudiant{matricule=" + matricule_ + ", nom=" + nom_ + "}";
    }

//setters
public void setMatricule(String matricule){
if (matricule == null || matricule.isBlank()){
throw new IllegalArgumentException("Le matricule ne peut pas être vide");
}
this.matricule_ = matricule;
}


public void afficher(){
System.out.println("MAtricule : " + this.matricule_ + " Nom :" + this.nom_);
}
}