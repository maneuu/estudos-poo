package ws_emanoel;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class IMC {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		double peso = 0;
		double altura = 0;
		try {
			String p = JOptionPane.showInputDialog("Qual é peso?");
			String a = JOptionPane.showInputDialog("Qual é altura?");
			peso = Double.parseDouble(p);
			altura = Double.parseDouble(a);
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "numero invalido");
			System.exit(0); // termina programa
		}
		double imc = peso / Math.pow(altura, 2);
		System.out.println(imc);
		if (imc < 18.5)
			System.out.println("abaixo do normal");
		else if (imc < 25)
			System.out.println("normal");
		else if (imc < 30)
			System.out.println("acima do normal");
		else if (imc < 35)
			System.out.println("obesidade 1");
		else if (imc < 40)
			System.out.println("obesidade 2");
		else
			System.out.println("Morbidade");
	}
}
