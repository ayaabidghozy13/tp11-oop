package pack;

public class ThermostatConnecte extends ObjetConnecte {
	double temp_consigne=22, temp_actu=20;

	public ThermostatConnecte(String id, boolean etat, String date_nais, double temp_consigne, double temp_actu) {
		super(id, etat, date_nais);
		this.temp_consigne = temp_consigne;
		this.temp_actu = temp_actu;
	}

	public ThermostatConnecte(String id, boolean etat, String date_nais) {
		super(id, etat, date_nais);
	}

	public double getTemp_consigne() {
		return temp_consigne;
	}

	public double getTemp_actu() {
		return temp_actu;
	}
	
	public void modifierConsigne(double temp_consigne) {
		this.allumer();
		this.temp_consigne = temp_consigne;
	}

	public void modifierTempérature(double temp_act) {
		this.allumer();
		this.temp_actu = temp_act;
	}
	
	@Override
	public String toString() {
		return "ThermostatConnecte = "+ super.getId() + " / " + ((super.getEtat())? "allume" : "eteint") + " / " + super.getDate_act() + " / consigne = "+ temp_consigne + " / temperature = "+ temp_actu;
	}
	
	
}
