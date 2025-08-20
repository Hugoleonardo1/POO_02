package POO_02;

public class Animal {
	String pelagem;
	String especie;
	String cor;
	String altura;

	public String getPelagem() {
		return pelagem;
	}

	public void setPelagem(String pelagem) {
		this.pelagem = pelagem;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getAltura() {
		return altura;
	}

	public void setAltura(String altura) {
		this.altura = altura;
	}

	public String correr() {
		return "Correndo";
	}

	public String reproduzir() {
		return "Reproduzindo";
	}

	public String comer() {
		return "Comendo";
	}

	public String dormir() {
		return "Dormindo";
	}

}
