
public abstract class Conta {
	
	private static final int AGENCIA_PADRAO = 1;
	private static int SEQUENCIAL = 1;
	
	
	protected int agencia;
	protected int numeroConta;
	protected double saldo;
	private Cliente cliente;
	
	public Conta(Cliente cliente) {
		this.cliente = cliente;
		this.agencia = AGENCIA_PADRAO;
		this.numeroConta = SEQUENCIAL++;
	}
		
	
	public int getAgencia() {
		return agencia;
	}

	public int getNumeroConta() {
		return numeroConta;
	}

	public double getSaldo() {
		return saldo;
	}
	
	public Cliente getCliente() {
		return cliente;
	}
		
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public abstract void sacar(double valor);
	

	public void depositar(double valor) {
		saldo += valor;		
	}
	
	public void transferir(double valor, Conta contaDestino) {
		saldo -= valor;
		contaDestino.depositar(valor);		
	}	
	
	public void imprimirExtrato() {
		System.out.println("Cliente: " + this.cliente.getNome());
		System.out.println("Agencia: " + this.agencia);
		System.out.println("Conta: " + this.numeroConta);
		System.out.println("Saldo: " + this.saldo);
		
	}
	

}
