import java.util.ArrayList;
import java.util.List;

public class Banco {

	private String nomeBanco;
	private int codigoBanco;
	private String enderecoBanco;
	private List<Conta> contas = new ArrayList<>();
	
	public Banco(String nomeBanco, int codigoBanco, String enderecoBanco) {
		super();
		this.nomeBanco = nomeBanco;
		this.codigoBanco = codigoBanco;
		this.enderecoBanco = enderecoBanco;
	}
		
	public String getNomeBanco() {
		return nomeBanco;
	}
	public void setNomeBanco(String nomeBanco) {
		this.nomeBanco = nomeBanco;
	}
	public int getCodigoBanco() {
		return codigoBanco;
	}
	public void setCodigoBanco(int codigoBanco) {
		this.codigoBanco = codigoBanco;
	}
	public String getEnderecoBanco() {
		return enderecoBanco;
	}
	public void setEnderecoBanco(String enderecoBanco) {
		this.enderecoBanco = enderecoBanco;
	}
	public List<Conta> getContas() {
		return contas;
	}
	

	@Override
	public String toString() {
		return "\n Banco \n Nome: " + nomeBanco + "  \n Código: " + codigoBanco + " \n Endereço: " + enderecoBanco + " \n contas: " + contas;
	}	
	
	
	
}
