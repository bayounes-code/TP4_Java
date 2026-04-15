package tp4;

public class ComptePremium extends Compte {
	private double plafondRetrait;
	
	public ComptePremium(String titulaire,String numero, double solde,double plafondRetrait) {
		super(titulaire, numero, solde);
		this.plafondRetrait  = plafondRetrait;
	}
	@Override
	public void retirer(double montant) {
		if (montant>0 && this.solde>=montant && montant<=this.plafondRetrait) this.solde -= montant;
		else System.out.println("le retirer n'est pas réalisé ");
	}
}
