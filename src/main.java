public class main {

    public static void main(String[] args) {
        
    	
    	//reflexion a avoir sur le boolean valide je verrais plus les cours en enum plutot qu'autre chose mais le statut validé ou non depend de l'etudiant du coup ... pas adapté pour une enum
        Cours cours1 = new Cours(1, "Français", 35f, true);
        Cours cours2 = new Cours(2, "Maths", 40.5f, true);
        Cours cours3 = new Cours(3, "EPS", 55f, true);
    
        // Affichage automatique via toString()
        //System.out.println(cours1);
        
        Etudiant etudiant1 = new Etudiant(1,"Dupont","Laura");
        
        etudiant1.addCours(cours3);
        etudiant1.addCours(cours1);
        cours3.setValide(false);
        System.out.println(etudiant1.toString());
    }
    
    
}
