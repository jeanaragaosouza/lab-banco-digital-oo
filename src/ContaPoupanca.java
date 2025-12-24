
public class ContaPoupanca extends Conta {

	private static double taxaSaque = 5;
	private static double limiteSaque = 250;

	public ContaPoupanca(Cliente cliente) {
		super(cliente);
	}

	@Override
	public void imprimirExtrato() {
		System.out.println("\n==== Conta Poupança ====");
		super.imprimirExtrato();
	}

	@Override
	public void sacar(double valor) {
		if (valor < saldo) {
			if (valor <= limiteSaque) {
				this.saldo -= valor + taxaSaque;
			} else {
				System.out.println("O valor excedeu o limite de saque");
			}
		}else {
			System.out.println("Saldo insulficiente");
		}

	}

	@Override
	public String toString() {
		return "Conta Poupanca: Agência: " + getAgencia() + ", Numero Conta: " + getNumeroConta() + ", Cliente: " + getCliente().getNome();
	}
	
	

}
