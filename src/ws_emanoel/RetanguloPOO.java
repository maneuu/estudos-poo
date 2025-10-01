package ws_emanoel;

public class RetanguloPOO {

    public static void main(String[] args) {
        // Cria dois retângulos para realizar os testes
        Retangulo r1 = new Retangulo(1, 3, 4);
        Retangulo r2 = new Retangulo(2, 5, 5);

        // Teste: calcularArea
        System.out.println("Área do r1: " + r1.calcularArea());
        System.out.println("Área do r2: " + r2.calcularArea());
        System.out.println();

        // Teste: calcularPerimetro
        System.out.println("Perímetro do r1: " + r1.calcularPerimentro());
        System.out.println("Perímetro do r2: " + r2.calcularPerimentro());
        System.out.println();

        // Teste: calcularDiagonal
        System.out.println("Diagonal do r1: " + r1.calcularDiagonal());
        System.out.println("Diagonal do r2: " + r2.calcularDiagonal());
        System.out.println();

        // Teste: isSquare
        System.out.println("r1 é quadrado? " + r1.isSquare());
        System.out.println("r2 é quadrado? " + r2.isSquare());
        System.out.println();

        // Teste: enquadrar
        System.out.println("Antes de enquadrar r1: " + r1);
        r1.enquadrar();
        System.out.println("Depois de enquadrar r1: " + r1);
        System.out.println("r1 é quadrado? " + r1.isSquare());
        System.out.println();

        // Teste: maior
        System.out.println("r1 tem área maior que r2? " + r1.maior(r2));
        System.out.println("r2 tem área maior que r1? " + r2.maior(r1));
        System.out.println();

        // Teste: dimensoesIguais
        System.out.println("r1 e r2 têm dimensões iguais? " + r1.dimensoesIguais(r2));

        // Teste: toString
        System.out.println("\nDetalhes do r1: " + r1);
        System.out.println("Detalhes do r2: " + r2);
    }
}