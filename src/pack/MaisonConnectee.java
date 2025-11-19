package pack;
import java.util.ArrayList;

public class MaisonConnectee {
	String nom;
	ArrayList<ObjetConnecte> LObj = new ArrayList<ObjetConnecte>();;
	public MaisonConnectee(String nom, ArrayList<ObjetConnecte> lObj) {
		this.nom = nom;
		LObj = lObj;
	}
	
	public MaisonConnectee(String nom) {
		this.nom = nom;
	}
	
	public String getNom() {
		return nom;
	}
	
	public ArrayList<ObjetConnecte> getLObj() {
		return LObj;
	}

	public void ajouterObjet(ObjetConnecte obj) {
		LObj.add(obj);
	}
	
	public void afficherObjets() {
		System.out.println("====== contenu de la maison ======");
		for (ObjetConnecte obj : LObj) {
			System.out.println(obj);
		}
	}
	
	public double moyenneTemperature() {
	    double temp = 0; 
	    int compt = 0;

	    for (ObjetConnecte obj : LObj) {
	        if (obj instanceof ThermostatConnecte) {
	            ThermostatConnecte thermostat = (ThermostatConnecte) obj;
	            temp += thermostat.getTemp_actu();
	            compt++;
	            
	        }
	    }
	    return (compt > 0)? temp / compt : 0; 
	}

}
	
