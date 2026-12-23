package homework;
import static org.junit.jupiter.api.Assertions.*;



import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CompteBancaireTest {

    private CompteBancaire compte;

    @BeforeAll
    static void debutDesTests() {
        System.out.println(" Debut des tests de CompteBancaire ");
    }

    @AfterAll
    static void finDesTests() {
        System.out.println(" Fin des tests de CompteBancaire ");
    }

    @BeforeEach
    void init() {
        compte = new CompteBancaire("1", "Ali", 1000);
    }

    @AfterEach
    void nettoyer() {
        compte = null;
    }

    // ---------------- deposer ----------------
    @Nested
    @Tag("depot")
    @DisplayName("Tests de deposer()")
    class DeposerTests {

        @Test
        @DisplayName("Depot valide : le solde augmente")
        void depotValide() {
            compte.deposer(250);
            assertEquals(1250, compte.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Depot de 0 : exception")
        void depotZero() {
            assertThrows(IllegalArgumentException.class, () -> compte.deposer(0));
        }

        @Test
        @DisplayName("Depot negatif : exception")
        void depotNegatif() {
            assertThrows(IllegalArgumentException.class, () -> compte.deposer(-5));
        }

        @Test
        @DisplayName("Depot refuse : le solde ne change pas")
        void depotRefuseSoldeInchange() {
            assertThrows(IllegalArgumentException.class, () -> compte.deposer(-5));
            assertEquals(1000, compte.getSolde(), 0.001);
        }
        
        
        @RepeatedTest(
        	    value = 5,
        	    name = "{displayName} - {currentRepetition}/{totalRepetitions}"
        	)
        	@DisplayName("Test Depot Repetitif")
        	void depotRepeated() {

        	    compte.deposer(100);

        	    assertEquals(1100, compte.getSolde(), 0.001);
        	}
        
        @ParameterizedTest
        @ValueSource(doubles = {100, 200, 500, 1000})
        void depotAvecPlusieursMontants(double montant) {

            compte.deposer(montant);

            assertEquals(
                1000 + montant,
                compte.getSolde(),
                0.001
            );
        }
    }

    // ---------------- retirer ----------------
    @Nested
    @Tag ("retrait")
    @DisplayName("Tests de retirer()")
    class RetirerTests {

        @Test
        @DisplayName("Retrait inferieur au solde")
        void retraitValide() {
            assertTrue(compte.retirer(300));
            assertEquals(700, compte.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Retrait egal au solde")
        void retraitEgalSolde() {
            assertTrue(compte.retirer(1000));
            assertEquals(0, compte.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Retrait superieur au solde : false")
        void retraitTropGrand() {
            assertFalse(compte.retirer(1500));
        }

        @Test
        @DisplayName("Retrait refuse : le solde ne change pas")
        void retraitRefuseSoldeInchange() {
            compte.retirer(1500);
            assertEquals(1000, compte.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Retrait negatif : false")
        void retraitNegatif() {
            assertFalse(compte.retirer(-100));
            assertEquals(1000, compte.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Retrait de zero : false")
        void retraitZero() {
            assertFalse(compte.retirer(0));
            assertEquals(1000, compte.getSolde(), 0.001);
        }

        @Test
        @DisplayName("Depot refuse : pas enregistre")
        void depotRefuseNonEnregistre() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> compte.deposer(-50));

            assertTrue(compte.getOperations().isEmpty());
        }
        
        @ParameterizedTest
        @CsvSource({
            "1000, 300, true",
            "1000, 1000, true",
            "1000, 1500, false",
            "500, 600, false"
        })
        void retraitAvecPlusieursCas(
                double solde,
                double montant,
                boolean expected) {

            compte = new CompteBancaire("1", "Ali", solde);

            assertEquals(expected, compte.retirer(montant));
        }
        
        
    }

    // ---------------- estVide ----------------
    @Nested
    @DisplayName("Tests de estVide()")
    class EstVideTests {

        @Test
        @DisplayName("Compte avec solde 0 : vide")
        void compteVide() {
            CompteBancaire vide = new CompteBancaire("2", "Sara", 0);
            assertTrue(vide.estVide());
        }

        @Test
        @DisplayName("Compte avec solde > 0 : pas vide")
        void comptePasVide() {
            assertFalse(compte.estVide());
        }

        @Test
        @DisplayName("Apres retrait de tout le solde : vide")
        void videApresRetrait() {
            compte.retirer(1000);
            assertTrue(compte.estVide());
        }
    }

    // ---------------- getOperations ----------------
    @Nested
    @DisplayName("Tests de getOperations()")
    class OperationsTests {

        @Test
        @DisplayName("Compte neuf : aucune operation")
        void aucuneOperation() {
            assertTrue(compte.getOperations().isEmpty());
        }

        @Disabled
		@Test
        @DisplayName("Depot et retrait enregistres avec le bon signe")
        void operationsEnregistrees() {
            compte.deposer(250);
            compte.retirer(300);
            assertEquals(
            	    java.util.Arrays.asList(250.0, -300.0),
            	    compte.getOperations()
            	);
        }

        @Test
        @DisplayName("Retrait refuse : pas enregistre")
        void retraitRefuseNonEnregistre() {
            compte.retirer(5000);
            assertTrue(compte.getOperations().isEmpty());
        }

    }
}