package hhh;


import java.util.HashMap;
import java.util.Map;

public class GestionnaireStock {

    // Store products and their quantities
    private Map<String, Integer> stock = new HashMap<>();

    // Add a new product
    public void ajouterProduit(String nom, int quantite) {

        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (stock.containsKey(nom)) {
            throw new IllegalArgumentException("Product already exists");
        }

        stock.put(nom, quantite);
    }

    // Sell a product
    public boolean vendreProduit(String nom, int quantite) {

        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (!stock.containsKey(nom)) {
            return false;
        }

        int quantiteActuelle = stock.get(nom);

        if (quantite > quantiteActuelle) {
            return false;
        }

        stock.put(nom, quantiteActuelle - quantite);

        return true;
    }

    // Get the quantity of a product
    public int getQuantite(String nom) {
        return stock.getOrDefault(nom, 0);
    }

    // Check if a product is available
    public boolean estDisponible(String nom) {
        return stock.containsKey(nom) && stock.get(nom) > 0;
    }
}
