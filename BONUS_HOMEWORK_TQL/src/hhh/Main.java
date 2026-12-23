package hhh;


public class Main {

    public static void main(String[] args) {

        // Create a stock manager
        GestionnaireStock stock = new GestionnaireStock();

        // Add products
        stock.ajouterProduit("PC", 10);
        stock.ajouterProduit("Mouse", 20);
        stock.ajouterProduit("Keyboard", 5);

        // Display initial stock
        System.out.println("Initial Stock:");
        System.out.println("PC: " + stock.getQuantite("PC"));
        System.out.println("Mouse: " + stock.getQuantite("Mouse"));
        System.out.println("Keyboard: " + stock.getQuantite("Keyboard"));

        // Sell products
        System.out.println("\nSelling 3 PCs...");
        boolean resultat = stock.vendreProduit("PC", 3);

        if (resultat) {
            System.out.println("Sale successful!");
        } else {
            System.out.println("Sale failed!");
        }

        // Display stock after selling
        System.out.println("\nStock after sale:");
        System.out.println("PC: " + stock.getQuantite("PC"));

        // Check product availability
        System.out.println("\nIs PC available? " + stock.estDisponible("PC"));
        System.out.println("Is Phone available? " + stock.estDisponible("Phone"));
    }
}

