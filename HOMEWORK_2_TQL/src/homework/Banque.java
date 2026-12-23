package homework;
import java.util.ArrayList;
import java.util.List;

public class Banque {

    // Attribut : la liste des comptes
    private List<CompteBancaire> comptes;

    // Constructeur
    public Banque() {
        this.comptes = new ArrayList<>();
    }

    // Ouvrir un compte
    public CompteBancaire ouvrirCompte(String numero, String titulaire, double soldeInitial) {
        CompteBancaire compte = new CompteBancaire(numero, titulaire, soldeInitial);
        comptes.add(compte);
        return compte;
    }

    // Trouver un compte à partir de son numéro
    public CompteBancaire trouverCompte(String numero) {
        if (numero == null) {
            return null;
        }
        for (CompteBancaire c : comptes) {
            if (numero.equals(c.getNumero())) {
                return c;
            }
        }
        return null; // aucun compte trouvé
    }

    // Virement
    public boolean virer(String source2, String dest2, double montant) {
        if (montant <= 0) {
            return false;
        }

        CompteBancaire source = trouverCompte(source2);
        CompteBancaire dest = trouverCompte(dest2);

        if (source == null || dest == null) {
            return false;
        }

        boolean retraitReussi = source.retirer(montant);

        if (retraitReussi == false) {
            return false;
        }

        dest.deposer(montant);
        return true;
    }

}