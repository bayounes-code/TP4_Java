package tp4;

public class CompteEpargne extends Compte  {
	private double tauxInteret;
	public CompteEpargne(String titulaire,String numero, double solde,double tauxInteret) {
		super(titulaire, numero, solde);
		this.tauxInteret = tauxInteret;
	}
	
	public void calculerInteret() {
		solde = solde*(1 + tauxInteret); 
	}
	@Override
	public void retirer(double montant) {
		if (montant>0 && this.solde >=montant) this.solde -= montant;
		else System.out.println("le retirer n'est pas réalisé ");
	}

}
