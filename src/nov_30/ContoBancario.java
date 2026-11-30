package nov_30;

public class ContoBancario {
	public String nome; //dichiaro il nome del correntista-variabile testuale 
	public String cognome; //dichiaro il cognome del correntista-variabile testuale 
	public double saldo; //dichiaro il saldo del conto-variabile numerica decimale 
	public double importoVersamento; //dichiaro l'importo da versare -variabile numerica decimale 
	public double importoPrelievo; //dichiaro l'importo da prelevare -variabile numerica decimale 
	public int tassoInteresse; //dichiaro la percentuale d'interesse applicata-variabile numerica intera
	
	
	public void effettuaVersamento() { //metodo che aggiunge il versamentp al saldo 
		saldo = saldo + importoVersamento;
		System.out.println("Versamento: " + importoVersamento + " euro ");
		System.out.println("Saldo aggiornato: " + saldo + " euro ");
	}
		
	public void effettuaPrelievo() { //metodo che toglie il prelievo dal saldo 
		saldo = saldo - importoPrelievo;
		System.out.println("Prelievo: " + importoPrelievo + " euro ");
		System.out.println("Saldo aggiornato: " + saldo + " euro ");
	}
	
	public void calcolaInteresse() { // metodo che calcola (aggiunge) l'interesse applicato al saldo 
		saldo = saldo + saldo * tassoInteresse / 100;
		System.out.println("Saldo con interesse del " + tassoInteresse + "%: " + saldo + " euro ");
	}

}
