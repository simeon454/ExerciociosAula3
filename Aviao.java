package aula3;

public class Aviao {
	String modelo;
	int ano;
	String companhia;
	double tamanho;
	
	String Pilotar;
	String EmitirSom;
	String Voar;
	String Pousar;
	
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String marca) {
		this.modelo = marca;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	public String getCompanhia() {
		return companhia;
	}
	public void setCompanhia(String companhia) {
		this.companhia = companhia;
	}
	public double getTamanho() {
		return tamanho;
	}
	public void setTamanho(double tamanho) {
		this.tamanho = tamanho;
	}
}