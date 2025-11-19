package pack;

public class Main {
	public static void main(String[] args) {
		ObjetConnecte objet1 = new ObjetConnecte("001",false,"01-01-2024");
		System.out.println(objet1);
		objet1.allumer();
		System.out.println(objet1);
		
		System.out.println("-----------------------------------------------");
		
		MontreConnectee montre1 = new MontreConnectee("002", false, "02-02-2024", 100, 80);
		System.out.println(montre1);
		montre1.modifierFrequence(75);
		montre1.modifierPas(5000);
		System.out.println(montre1);
		
		System.out.println("-----------------------------------------------");
		
		ThermostatConnecte thermostat1 = new ThermostatConnecte("003", false,"03-03-2024",1.0,9.0);
		System.out.println(thermostat1);
		thermostat1.modifierConsigne(24.0);
		thermostat1.modifierTempérature(23.0);
		System.out.println(thermostat1);
		
		System.out.println("-----------------------------------------------");
		
		MaisonConnectee maison1 = new MaisonConnectee("Maison_Intelligente");
		maison1.ajouterObjet(montre1);
		maison1.ajouterObjet(thermostat1);
		
		maison1.afficherObjets();
		System.out.println("Temperature moyenne des thermostats : "+ maison1.moyenneTemperature());
		
	}
}
