package ws_emanoel;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class fileCode {

    public static void main(String[] args) {
        // Parte 1: Gravar o arquivo
        try (FileWriter writer = new FileWriter("saida.txt")) {

            Random random = new Random();
            Set<Integer> numeros = new HashSet<>();

            while (numeros.size() < 16) {
                numeros.add(random.nextInt(1, 60)); // Java 17+
                // Se estiver usando Java 8: numeros.add(random.nextInt(59) + 1);
            }

            for (int n : numeros) {
                writer.write(n + "\n");
            }

            System.out.println("Arquivo gravado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());
        }

        // Parte 2: Ler e exibir o conteúdo do arquivo
        System.out.println("\nConteúdo do arquivo:");
        try {
            File arquivo = new File("saida.txt");
            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                System.out.println(" - " + linha);
            }

            leitor.close();

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}
