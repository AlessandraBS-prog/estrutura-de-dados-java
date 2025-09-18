import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FilaBanco {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        Scanner entrada = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Fila do Banco ===");
            System.out.println("1 - Adicionar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Chamar cliente");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do cliente: ");
                    String nome = entrada.nextLine();
                    fila.add(nome);
                    System.out.println("\nCliente Adicionado!");
                    System.out.println("Fila:");
                    for (String cliente : fila) {
                        System.out.println(cliente);
                    }
                    break;
                case 2:
                    System.out.println("\nLista de Clientes na Fila:");
                    for (String cliente : fila) {
                        System.out.println(cliente);
                    }
                    break;
                case 3:
                    if (fila.isEmpty()) {
                        System.out.println("\nA Fila está vazia!");
                    } else {
                        fila.poll();
                        System.out.println("\nO Cliente foi Chamado!");
                        System.out.println("Fila:");
                        for (String cliente : fila) {
                            System.out.println(cliente);
                        }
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
