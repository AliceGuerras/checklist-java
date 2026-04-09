import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        ArrayList<tarefa> listaDeTarefas = new ArrayList<>();
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;

        while (opcao !=4) {
            System.out.println("\n--- GESTÃO DE TAREFAS ---");
            System.out.println("1. Nova Tarefa");
            System.out.println("2. Ver lista");
            System.out.println("3. Concluir Tarefa");
            System.out.println("4. Sair");
            System.out.println("5. Escolha uma opção: ");

            opcao = leitor.nextInt();
            leitor.nextLine();

            if (opcao == 1) {
                System.out.print("O que precisa fazer? ");
                String desc = leitor.nextLine();
                listaDeTarefas.add(new tarefa(desc));
                System.out.println("Tarefa salva!");

            } else if (opcao == 2) {
                System.out.println("\nSUAS TAREFAS:");
                for (int i = 0; i < listaDeTarefas.size(); i++) {
                    System.out.println(i + ". " + listaDeTarefas.get(i));
                }
            } else if (opcao == 3) {
                System.out.print("Digite o número de tarefas que terminou: ");
                int indice = leitor.nextInt();
                if (indice >= 0 && indice < listaDeTarefas.size()) {
                    listaDeTarefas.get(indice).setConcluida(true);
                    System.out.println("Parabéns por concluir!");
                } else {
                    System.out.println("Numero inválido.");
                }
            }
        }
        System.out.println("Encerrando... Bom descanso!");
        leitor.close();
    }
}