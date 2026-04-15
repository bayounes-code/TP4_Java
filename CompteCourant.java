package tp4;

public class CompteCourant extends Compte {
	private double decouvertAutorise;
	
	public CompteCourant(String titulaire,String numero, double solde ,double decouvertAutorise) {
		super(titulaire, numero, solde);
		this.decouvertAutorise = decouvertAutorise;
	}
	
	public void retirer(double montant) {
	    if (montant > 0 && montant <= (this.solde + this.decouvertAutorise)) {
	        this.solde -= montant; 
	    } else {
	        System.out.println("Le retrait n'est pas réalisé : dépassement du découvert.");
	    }
	}
	public void afficher() {
		super.afficher();
		System.out.println("Decouvert Autorise : "+ this.decouvertAutorise);
	}

}
