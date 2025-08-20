package POO_02;

public class Aviao {

	String modelo;
	String nome_dos_passageiros;
	int n_de_passageiros;
	String comprimento;

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getNome_dos_passageiros() {
		return nome_dos_passageiros;
	}

	public void setNome_dos_passageiros(String nome_dos_passageiros) {
		this.nome_dos_passageiros = nome_dos_passageiros;
	}

	public int getN_de_passageiros() {
		return n_de_passageiros;
	}

	public void setN_de_passageiros(int n_de_passageiros) {
		this.n_de_passageiros = n_de_passageiros;
	}

	public String getComprimento() {
		return comprimento;
	}

	public void setComprimento(String comprimento) {
		this.comprimento = comprimento;
	}

	public String voar() {
		return "Voando";

	}

	public String pousar() {
		return "Pousando";
	}

	public String aumentarvelocidade() {
		return "Aumentando a velocidade";
	}

	public String desacelerarvelocidade() {
		return "Desacelerando a velocidade";
	}
}
