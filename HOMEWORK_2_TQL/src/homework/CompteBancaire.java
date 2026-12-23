package homework;
import java.util.ArrayList;
import java.util.List;

public class CompteBancaire {
	private String numero;
	private String titulaire;
	private double solde;
	private List<Double> operations;
	
	

	public CompteBancaire(String numero, String titulaire, double solde) {
		this.numero = numero;
		this.titulaire = titulaire;
		this.solde = solde;
		this.operations = new ArrayList<>();
		
	}

	//deposer de l'argent
	public void deposer(double montant) {
		if(montant <= 0) {
			throw new IllegalArgumentException("Le montant doit etre > 0");
		}
		solde+=montant;
		operations.add(montant);
	}
	// retier de l'argent 
	public Boolean retirer (double montant) {
		if(montant <= 0 || montant > solde) {
			return false;
		}
		solde-=montant;
		operations.add(-montant);
		return true;
	}
	
    // Le compte est vide 
    public boolean estVide() {
        return solde == 0;
    }
	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getTitulaire() {
		return titulaire;
	}

	public void setTitulaire(String titulaire) {
		this.titulaire = titulaire;
	}

	public double getSolde() {
		return solde;
	}

	public void setSolde(double solde) {
		this.solde = solde;
	}
	public List<Double> getOperations() {
        return new ArrayList<>(operations);
	}

	public void setOperations(List<Double> operations) {
		this.operations = operations;
	}

}