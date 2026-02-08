import java.util.ArrayList;

public class Etudiant {
	private int idEtudiant;
	private String nom;
	private String prenom;
	private ArrayList<Cours> lesCours;

	//Constructeur
	public Etudiant(int idEtudiant,String nom,String prenom) {
		this.idEtudiant=idEtudiant;
		this.nom = nom;
		this.prenom = prenom;
		this.lesCours = new ArrayList<>();
	}
	
	//addCours
	public void addCours(Cours cours) {
		lesCours.add(cours);		
	}
	
	//prixTotal
	public float getPrixTotal(){
		float prixTotal = 0;
		for(Cours cours : lesCours){
			prixTotal += cours.getCout();
		}
		return prixTotal;
	}
	
	//nbCours
	public int getNombreCours() {
		int nbCours = 0;
		for(Cours c : lesCours) {
			nbCours++;
		}
		return nbCours;
	}
	
	//coursValides
	public int getNbCoursValides() {
		int nbCoursValides = 0;
		for(Cours c : lesCours) {
			if(c.getValide()==true) {
				nbCoursValides++;
			}
		}
		return nbCoursValides;
	}
	
	//toString
	@Override
	public String toString() {
		return ("idEtudiant = "+ idEtudiant + "; nom = " + nom +  "; prenom = " + prenom + "; nbCours = " + getNombreCours() + "; nbCoursValides = " + getNbCoursValides() + "; prixTotal = " + getPrixTotal() );
	}
}
