
public class ContaCorrente extends Conta {
	private static double taxaSaque = 10;
	private static double limiteSaque = 500;
	
	public ContaCorrente(Cliente cliente) {		
		super(cliente);		
	}	

	@Override
	public void imprimirExtrato() {
		System.out.println("\n==== Conta Corrente ====");
		super.imprimirExtrato();	
	}

	@Override
	public void sacar(double valor) {
		if (valor < saldo) {
			if (valor <= limiteSaque) {
				this.saldo -= valor + taxaSaque;
			} else {
				throw new RuntimeException("O valor excedeu o limite de saque");
			}
		}else {
			throw new RuntimeException("Saldo insulficiente");
		}
			
	}

	@Override
	public String toString() {
		return "Conta Corrente agencia: " + getAgencia() + ", Numero Conta: " + getNumeroConta() + ", Cliente: " + getCliente().getNome();
	}
	
	
	
}
