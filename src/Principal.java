import java.util.Locale;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);		
		Banco bc = new Banco("Bradesco", 130, "Rua A, 100");
				
		Cliente c = new Cliente("Joao", "12345678912");
		ContaCorrente cc= new ContaCorrente(c);
		
		Cliente c2 = new Cliente("Maria", "98765432198");
		ContaPoupanca cp= new ContaPoupanca(c2);	
		
	}

}
