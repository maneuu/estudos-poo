package ws_emanoel;

import java.util.Random;

public class NumAleatorio {

	public static void main(String[] args) {
		Random sorteio = new Random();
		int numero;
		int count = 0;
		do {
			numero = sorteio.nextInt(1, 60);
			System.out.println(numero);
			count+= 1;
		} while (numero != 51);
		System.out.printf("foram executadas %d execuções", count);
	}

}
