package nov_30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		//1° correntista : versamento, prelievo, calcolo dell'interesse
		ContoBancario conto1; //dichiaro un oggetto di tipo ContoBancario
		conto1 = new ContoBancario(); //creo l'oggetto conto1 riferito alla classe  ContoBancario
		conto1.nome = "Sara";
		conto1.cognome ="Pizzolla";
		conto1.saldo = 9000;
		System.out.println("Correntista: " + conto1.nome + " " + conto1.cognome);
		System.out.println("Saldo iniziale: " + conto1.saldo + " euro ");
		conto1.importoVersamento = 500;
		conto1.effettuaVersamento();
		conto1.importoPrelievo = 300;
		conto1.effettuaPrelievo();
		conto1.tassoInteresse = 4;
		conto1.calcolaInteresse();
		System.out.println(); //rigo vuoto
		
		//2° correntista: versamento, prelievo
		ContoBancario conto2;
		conto2 = new ContoBancario();
		conto2.nome = "Raffaele";
		conto2.cognome ="Abate";
		conto2.saldo = 6000;
		System.out.println("Correntista: " + conto2.nome + " " +conto2.cognome);
		System.out.println("Saldo iniziale: " + conto2.saldo + " euro");
		conto2.importoVersamento = 2400;
		conto2.effettuaVersamento();
		conto2.importoPrelievo = 1000;
		conto2.effettuaPrelievo();
		System.out.println(); //rigo vuoto
		
		//3° correntista: prelievo, calcolo dell'interesse
		ContoBancario conto3;
		conto3 = new ContoBancario();
		conto3.nome = "Antonio";
		conto3.cognome = "Ruggiero";
		conto3.saldo = 650;
		System.out.println("Correntista: " + conto3.nome + " " + conto3.cognome);
		System.out.println("Saldo iniziale: " + conto3.saldo + " euro ");
		conto3.importoPrelievo = 40;
		conto3.effettuaPrelievo();
		conto3.tassoInteresse = 2;
		conto3.calcolaInteresse();
		
	}

}

