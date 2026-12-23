package homework;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Banque banque = new Banque();

        // 1. Nombre de comptes
        System.out.print("Combien de comptes voulez-vous ouvrir ? ");
        int nb = sc.nextInt();
        sc.nextLine();

        CompteBancaire[] comptes = new CompteBancaire[nb];

        // 2. Ouvrir les comptes
        for (int i = 0; i < nb; i++) {

            System.out.println("\n--- Compte " + (i + 1) + " ---");

            System.out.print("Numero : ");
            String numero = sc.nextLine();

            while (banque.trouverCompte(numero) != null) {
                System.out.print("Numero deja utilise. Entrez un autre numero : ");
                numero = sc.nextLine();
            }

            System.out.print("Titulaire : ");
            String titulaire = sc.nextLine();

            System.out.print("Solde initial : ");
            double solde = sc.nextDouble();
            sc.nextLine();

            comptes[i] = banque.ouvrirCompte(numero, titulaire, solde);
        }

        // 3. Depot
        System.out.println("\n=== DEPOT ===");

        System.out.print("Numero du compte : ");
        String numero = sc.nextLine();

        CompteBancaire c = banque.trouverCompte(numero);

        if (c != null) {
            System.out.print("Montant a deposer : ");
            double montant = sc.nextDouble();
            sc.nextLine();

            try {
                c.deposer(montant);
                System.out.println("Depot effectue avec succes.");
            } catch (IllegalArgumentException e) {
                System.out.println("Depot refuse.");
            }

        } else {
            System.out.println("Compte introuvable.");
        }

        // 4. Retrait
        System.out.println("\n=== RETRAIT ===");

        System.out.print("Numero du compte : ");
        numero = sc.nextLine();

        c = banque.trouverCompte(numero);

        if (c != null) {

            System.out.print("Montant a retirer : ");
            double montant = sc.nextDouble();
            sc.nextLine();

            if (c.retirer(montant)) {
                System.out.println("Retrait effectue avec succes.");
            } else {
                System.out.println("Retrait refuse.");
            }

        } else {
            System.out.println("Compte introuvable.");
        }

        // 5. Virement
        System.out.println("\n=== VIREMENT ===");

        System.out.print("Numero du compte source : ");
        String source = sc.nextLine();

        System.out.print("Numero du compte destination : ");
        String dest = sc.nextLine();

        System.out.print("Montant a virer : ");
        double montant = sc.nextDouble();
        sc.nextLine();

        if (banque.virer(source, dest, montant)) {
            System.out.println("Virement effectue avec succes.");
        } else {
            System.out.println("Virement refuse.");
        }

        // 6. Afficher les resultats
        System.out.println("\n===== RESULTATS FINAUX =====");

        for (int i = 0; i < nb; i++) {

            System.out.println("\nCompte : " + comptes[i].getNumero());
            System.out.println("Titulaire : " + comptes[i].getTitulaire());
            System.out.println("Solde : " + comptes[i].getSolde());
            System.out.println("Operations : " + comptes[i].getOperations());
        }

        sc.close();
    }
}
