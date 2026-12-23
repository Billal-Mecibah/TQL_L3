package test;


import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import hhh.GestionnaireStock;

import org.junit.jupiter.params.provider.Arguments;

@Tag("bonus")
class GestionnaireStockTest {

    GestionnaireStock stock;

    // Create a new stock before each test
    @BeforeEach
    void setUp() {
        stock = new GestionnaireStock();
        stock.ajouterProduit("PC", 10);
        stock.ajouterProduit("Mouse", 20);
    }

    // 1Test selling products with CsvSource
    @ParameterizedTest
    @CsvSource({
        "PC, 3, true",
        "PC, 10, true",
        "PC, 15, false",
        "Phone, 2, false",
        "Mouse, 5, true"
    })
    void testerVente(String nom, int quantite, boolean resultatAttendu) {

        boolean resultat = stock.vendreProduit(nom, quantite);

        assertEquals(resultatAttendu, resultat);
    }

    // 2 Test adding products with MethodSource
    static List<Arguments> produits() {
        return Arrays.asList(
            Arguments.of("Keyboard", 5),
            Arguments.of("Screen", 8),
            Arguments.of("Printer", 3)
        );
    }

    @ParameterizedTest
    @MethodSource("produits")
    void testerAjoutProduit(String nom, int quantite) {

        stock.ajouterProduit(nom, quantite);

        assertEquals(quantite, stock.getQuantite(nom));
    }

    // 3 Test exceptions
    @Test
    void testerQuantiteInvalide() {

        assertThrows(IllegalArgumentException.class, () -> {
            stock.ajouterProduit("Tablet", 0);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            stock.vendreProduit("PC", -2);
        });
    }

    // Test adding the same product twice
    @Test
    void testerProduitExistant() {

        assertThrows(IllegalArgumentException.class, () -> {
            stock.ajouterProduit("PC", 5);
        });
    }

    // 4. Test multiple properties with assertAll
    @Test
    void testerProprietesProduit() {

        assertAll(
            () -> assertEquals(10, stock.getQuantite("PC")),
            () -> assertEquals(20, stock.getQuantite("Mouse")),
            () -> assertTrue(stock.estDisponible("PC")),
            () -> assertFalse(stock.estDisponible("Phone"))
        );
    }

    // 5. Test that stock does not change after a failed sale
    @Test
    void testerStockApresVenteEchouee() {

        int quantiteInitiale = stock.getQuantite("PC");

        boolean resultat = stock.vendreProduit("PC", 15);

        assertAll(
            () -> assertFalse(resultat),
            () -> assertEquals(quantiteInitiale, stock.getQuantite("PC"))
        );
    }
}

