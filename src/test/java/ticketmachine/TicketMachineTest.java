package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void doNotPrintIfNotEnoughMoney() {
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Pas assez d'argent, la machine ne doit pas imprimer");
	}

	@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void printIfEnoughMoney() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Assez d'argent, la machine doit imprimer");
	}

	@Test
	// S5 : Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void balanceDecrements() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance n'a pas été décrémentée du prix du ticket");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void testTotal() {
		machine.insertMoney(PRICE);
		// Avant impression : la caisse doit encore être à 0
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer avant l'impression");
		machine.printTicket();
		// Après impression : la caisse doit contenir le prix du ticket
		assertEquals(PRICE, machine.getTotal(), "Le total doit être augmenté du prix du ticket");
	}

	@Test
	// S7  refund() rend correctement la monnaie
	void testRefundAmount() {
		machine.insertMoney(20);
		assertEquals(20, machine.refund(), "refund() ne rend pas le bon montant");
	}

	@Test
	// S8  refund() remet la balance à zéro
	void testRefundResetsBalance() {
		machine.insertMoney(20);
		machine.refund();
		assertEquals(0, machine.getBalance(), "refund() ne remet pas la balance à zéro");
	}

	@Test
	// S9  on ne peut pas insérer un montant négatif
	void testInsertNegativeMoney() {
		assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(-10);
		}, "On ne doit pas pouvoir insérer un montant négatif");
	}

	@Test
	// S10  on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void testNegativeTicketPrice() {
		assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(-10);
		}, "On ne doit pas pouvoir créer une machine avec un prix négatif");
	}
}

