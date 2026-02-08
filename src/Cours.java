
public class Cours {
	
	public int idCours;
	public String  intitule;
	public float cout;
	public boolean valide;
	
	public Cours(int idCours,String  intitule,float cout,boolean valide) {
		this.idCours = idCours;
		this.intitule = intitule;
		this.cout = cout;
		this.valide = valide;
	}
	
	public float getCout() {
		return cout;
	}
	
	public boolean getValide() {
		return valide;
	}
	
	
	public void setValide(boolean valide) {
		this.valide = valide;
	}

	@Override
	public String toString() {
		return("idCours = "+ idCours + "; intitule = " + intitule + "; cout = " + cout + "; valide = " + valide);

	}

}
