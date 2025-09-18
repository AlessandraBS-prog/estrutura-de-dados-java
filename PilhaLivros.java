import java.util.Scanner;
import java.util.Stack;

public class PilhaLivros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Stack<String> pilha = new Stack<>();
        int opcao;

        do {
            System.out.println("\n=== Pilha de Livros ===");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Retirar livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine(); // limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do livro: ");
                    String livro = entrada.nextLine();
                    pilha.push(livro);
                    System.out.println("\nLivro Adicionado!");
                    break;
                case 2:
                    System.out.println("\nLivros na Pilha:");
                    for (int i = pilha.size() - 1; i >= 0; i--) {
                        System.out.println(pilha.get(i));
                    }
                    break;
                case 3:
                    if (pilha.isEmpty()) {
                        System.out.println("\nA pilha está vazia!");
                    } else {
                        String removido = pilha.pop();
                        System.out.println("\nLivro removido: " + removido);
                    }
                    break;
                case 0:
                    System.out.println("\nPrograma Finalizado!");
                    break;
                default:
                    System.out.println("\nOpção inválida!");
            }
        } while (opcao != 0);

        entrada.close();
    }
}
