package ws_emanoel;

public class Retangulo {
	public int id;
	public double largura;
	public double comprimento;

	/**
	 * @param id
	 * @param largura
	 * @param comprimento
	 */
	public Retangulo(int id, double largura, double comprimento) {
		super();
		this.id = id;
		this.largura = largura;
		this.comprimento = comprimento;
	}

	public double calcularArea() {
		return largura * comprimento;
	}

	public void enquadrar() {
		double media = (largura + comprimento) / 2;
		largura = media;
		comprimento = media;

	}

	public boolean isSquare() {
		if (largura == comprimento) {
			return true;
		}
		return false;
	}

	public String toString() {
		return "\nid= " + id + "\nlargura= " + largura + "\ncomprimento= " + comprimento;
	}

	public double calcularPerimentro() {
		return largura + comprimento;
	}

	public double calcularDiagonal() {
		return Math.sqrt(Math.pow(largura, 2) + Math.pow(comprimento, 2));
	}
	
	public boolean maior (Retangulo outro) {
		return this.calcularArea() > outro.calcularArea();
	}
	public boolean dimensoesIguais(Retangulo outro) {
		return (this.comprimento == outro.comprimento && this.largura == outro.largura);
	}

}
