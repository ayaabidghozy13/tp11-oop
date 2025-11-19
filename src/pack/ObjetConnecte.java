package pack;

public class ObjetConnecte {
	
	String id, date_act;
	boolean etat;
	
	public ObjetConnecte(String id, boolean etat,String date_nais) {
		this.id = id;
		this.date_act = date_nais;
		this.etat = etat;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getDate_act() {
		return date_act;
	}
	public void setDate_act(String date_nais) {
		this.date_act = date_nais;
	}
	public boolean getEtat() {
		return etat;
	}
	public void setEtat(boolean etat) {
		this.etat = etat;
	}
	
	@Override
	public String toString() {
		return this.getClass().getName()+" = "+ id + " / " + ((etat)? "allume" : "eteint") + " / " + date_act ;
	}
	
	public void allumer() {
		etat = true;
	}
	public void eteindre() {
		etat = false;
	}
	
}
