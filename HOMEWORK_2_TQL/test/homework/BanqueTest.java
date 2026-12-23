
package homework;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

class BanqueTest {

    private Banque banque;

    // Scenarios for parameterized transfer tests
    static Stream<Arguments> virementScenarios() {

        return Stream.of(

            // 1. Virement reussi
            Arguments.of(true, 1000.0, 500.0, 200.0,
                         true, 800.0, 700.0),

            // 2. Solde insuffisant
            Arguments.of(true, 100.0, 500.0, 200.0,
                         false, 100.0, 500.0),

            // 3. Compte destination inexistant
            Arguments.of(false, 1000.0, 500.0, 200.0,
                         false, 1000.0, 500.0),

            // 4. Montant invalide
            Arguments.of(true, 1000.0, 500.0, -100.0,
                         false, 1000.0, 500.0)
        );
    }

    // Before all tests
    @BeforeAll
    static void debutDesTests() {
        System.out.println("Debut des tests de Banque");
    }

    // After all tests
    @AfterAll
    static void finDesTests() {
        System.out.println("Fin des tests de Banque");
    }

    // Initialize before each test
    @BeforeEach
    void init() {
        banque = new Banque();

        banque.ouvrirCompte("1", "Ali", 1000);
        banque.ouvrirCompte("2", "Sara", 500);
    }

    // Clean after each test
    @AfterEach
    void nettoyer() {
        banque = null;
    }

    // =========================================
    // 1. TESTS OUVRIR COMPTE
    // =========================================

    @Nested
    @DisplayName("Tests de ouvrirCompte()")
    class OuvrirCompteTests {

        @Test
        @DisplayName("Le compte retourne n'est pas null")
        void compteNonNull() {

            CompteBancaire c =
                    banque.ouvrirCompte("3", "Omar", 200);

            assertNotNull(c);
        }

        @Test
        @DisplayName("Le compte a les bonnes valeurs")
        void bonnesValeurs() {

            CompteBancaire c =
                    banque.ouvrirCompte("3", "Omar", 200);

            assertEquals("3", c.getNumero());
            assertEquals("Omar", c.getTitulaire());
            assertEquals(200.0, c.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Le compte est ajoute a la banque")
        void compteAjoute() {

            CompteBancaire c =
                    banque.ouvrirCompte("3", "Omar", 200);

            assertSame(c, banque.trouverCompte("3"));
        }
    }

    // =========================================
    // 2. TESTS TROUVER COMPTE
    // =========================================

    @Nested
    @Tag("recherche")
    @DisplayName("Tests de trouverCompte()")
    class TrouverCompteTests {

        @Test
        @DisplayName("Numero existant : retourne le compte")
        void numeroExistant() {

            CompteBancaire c = banque.trouverCompte("1");

            assertNotNull(c);
            assertEquals("Ali", c.getTitulaire());
        }

        @Test
        @DisplayName("Numero inexistant : retourne null")
        void numeroInexistant() {

            CompteBancaire c = banque.trouverCompte("55");

            assertNull(c);
        }

        @ParameterizedTest
        @NullSource
        @EmptySource
        @DisplayName("Numero null ou vide : retourne null")
        void numeroInvalide(String numero) {

            assertNull(banque.trouverCompte(numero));
        }
    }

 
    // 3. TESTS VIREMENT


    @Nested
    @Tag("virement")
    @DisplayName("Tests de virer()")
    class VirerTests {

        @Test
        @DisplayName("Virement reussi")
        void virementReussi() {

            assertTrue(banque.virer("1", "2", 400));

            assertEquals(600.0,
                    banque.trouverCompte("1").getSolde(), 0.001);

            assertEquals(900.0,
                    banque.trouverCompte("2").getSolde(), 0.001);
        }

        @Test
        @DisplayName("Solde insuffisant : soldes inchanges")
        void soldeInsuffisant() {

            assertFalse(banque.virer("1", "2", 5000));

            assertEquals(1000.0,
                    banque.trouverCompte("1").getSolde(), 0.001);

            assertEquals(500.0,
                    banque.trouverCompte("2").getSolde(), 0.001);
        }

        @Test
        @DisplayName("Compte source inexistant")
        void sourceInexistante() {

            assertFalse(banque.virer("99", "2", 100));

            assertEquals(500.0,
                    banque.trouverCompte("2").getSolde(), 0.001);
        }

        @Test
        @DisplayName("Compte destination inexistant")
        void destinationInexistante() {

            assertFalse(banque.virer("1", "99", 100));

            assertEquals(1000.0,
                    banque.trouverCompte("1").getSolde(), 0.001);
        }

        @Test
        @DisplayName("Montant inferieur ou egal a zero")
        void montantInvalide() {

            assertFalse(banque.virer("1", "2", 0));

            assertFalse(banque.virer("1", "2", -50));

            assertEquals(1000.0,
                    banque.trouverCompte("1").getSolde(), 0.001);

            assertEquals(500.0,
                    banque.trouverCompte("2").getSolde(), 0.001);
        }


        //4. PARAMETERIZED TEST WITH METHODSOURCE


        @ParameterizedTest
        @MethodSource("homework.BanqueTest#virementScenarios")
        @DisplayName("Tests parametres des virements")
        void testVirement(
                boolean destinationExiste,
                double soldeSource,
                double soldeDest,
                double montant,
                boolean resultatAtt,
                double expectedSource,
                double expectedDest) {

            Banque b = new Banque();

            b.ouvrirCompte("C001", "Ali", soldeSource);

            if (destinationExiste) {
                b.ouvrirCompte("C002", "Sara", soldeDest);
            }

            boolean resultat = b.virer("C001", "C002", montant);

            assertEquals(resultatAtt, resultat);

            assertEquals(expectedSource,
                    b.trouverCompte("C001").getSolde(), 0.001);

            if (destinationExiste) {
                assertEquals(expectedDest,
                        b.trouverCompte("C002").getSolde(), 0.001);
            }
        }
}}
