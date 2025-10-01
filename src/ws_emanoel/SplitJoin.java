package ws_emanoel;

import java.util.Arrays;
import java.util.Scanner;

public class SplitJoin {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Insirar uma frase no input: ");
		String texto = sc.nextLine();
		String[] partes = texto.split(" ");
		System.out.println(Arrays.toString(partes));
		for (String palavra : partes) {
			System.out.println("\n" + palavra);
		}
		System.out.println("\n\nTexto junto (utilizando o join):");
		String textoJunto = String.join(";", partes);
		System.out.println(textoJunto);
		sc.close();
		
	}
}
