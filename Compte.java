package tp4;

public class Compte {
	protected String numero;
	protected String titulaire;
	protected double solde;
	
	public Compte(String titulaire,String numero, double solde ) {
		this.titulaire =titulaire;
		this.numero =numero;
		this.solde = solde;
	}
	// getters
	public String get_titulaire() {
		return this.titulaire;
	}
	public String get_numero() {
		return this.numero;
	}
	public double get_solde() {
		return this.solde;
	}
	
	// setters
	public void set_titulaire(String t) {
		if (t.length()==0) System.out.println("invalide titulaire");
		else this.titulaire = t;
		
	}
	public void set_numero(String n) {
		if (n.length() == 0) System.out.println("invalide numero");
		else this.numero = n;
		
	}
	public void set_solde(double s) {
		if (s < 0) System.out.println("sold est negative !");
		else this.solde = s;
	}
	// methods 
	public void deposer(double montant) {
		if (montant>0) this.solde += montant;
		else System.out.println("montant est negative !");
	}
	public void retirer(double montant) {
		if (montant>0 && this.solde>=montant) this.solde -= montant;
		else System.out.println("le retirer n'est pas réalisé ");
	}
	// 
	public void afficher() {
		System.out.printf("Numéro : %s, Titulaire : %s, Solde :%f \n", this.numero,this.titulaire,this.solde);
	}

}
