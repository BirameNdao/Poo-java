import sn.birame.l2gl.app.model.Etudiant;
import sn.birame.l2gl.app.model.Module;
import sn.birame.l2gl.app.model.Note;

public class Main {
public static void main(String[] args) {
System.out.println("TD2 OK - Java fonctionne !");

Etudiant etudiant1 =  new Etudiant("12345", "Birame");
etudiant1.afficher();


Etudiant etudiant2 = new Etudiant("98765", "Dierry");
etudiant2.afficher();

Etudiant etudiant3 = new Etudiant("54321");
etudiant3.afficher();

Module module1 = new Module("12nnek4", "Algorithme", 4);
module1.afficherModule();

Module module2 = new Module("88hhsk12", "Maths");
module2.afficherModule();

Note note1 = new Note(etudiant1, module1, 15);
note1.afficherNote();
note1.afficherPoints();
}

}