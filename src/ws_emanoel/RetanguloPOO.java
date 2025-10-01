package ws_emanoel;

public class RetanguloPOO {

	public static void main(String[] args) {
		Retangulo r = new Retangulo(1,1,7);
		System.out.println(r.calcularArea());
		r.largura = 3;
		r.comprimento = 4;
		System.out.println(r.calcularArea());
		
		r.enquadrar();
		System.out.println(r.largura);
		System.out.println(r.comprimento);
		
		System.out.println(r.isSquare());
		System.out.println(r);
	}

}
