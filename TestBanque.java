package tp4;

public class TestBanque {
	public static void main(String[] args) {
		Compte[] comptes = {new CompteCourant("Ahmed","094204",3000,500),
		                    new CompteEpargne("sara","492042",4200,0.03),
		                    new ComptePremium("jamal","34249",9000,2000),
		                    new CompteCourant("kamal","90234",7000,300)};
		for(Compte c : comptes) {
			c.deposer(300);
			c.retirer(3000);
			c.afficher();
		}
		System.out.println("les CompteEpargne :");
		for(Compte c : comptes) {
			if(c instanceof CompteEpargne ) {
				c.afficher();
			}
		}
		//Compte c = new CompteEpargne("sami","492342",4200,0.09);
		//CompteCourant cc = (CompteCourant) c;
	}

}
