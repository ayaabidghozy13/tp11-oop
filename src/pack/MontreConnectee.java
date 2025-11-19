package pack;

public class MontreConnectee extends ObjetConnecte{
	int nbr_pas=0,freq_card=70;

	public MontreConnectee(String id, boolean etat, String date_nais) {
		super(id, etat, date_nais);
	}

	public MontreConnectee(String id, boolean etat, String date_nais, int nbr_pas, int freq_card) {
		super(id, etat, date_nais);
		this.nbr_pas = nbr_pas;
		this.freq_card = freq_card;
	}

	public int getNbr_pas() {
		return nbr_pas;
	}

	public int getFreq_card() {
		return freq_card;
	}

	public void modifierPas(int nbr_pas) {
		this.nbr_pas = nbr_pas;
		this.allumer();
	}

	public void modifierFrequence(int freq_card) {
		this.freq_card = freq_card;
		this.allumer();
	}

	@Override
	public String toString() {
		return "MontreConnectee = "+ super.getId() + " / " + ((super.getEtat())? "allume" : "eteint") + " / " + super.getDate_act() + " / pas = "+ nbr_pas + " / frequence = "+ freq_card;
	}
	
	
	
	
}
