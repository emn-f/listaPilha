import java.util.Scanner;
import java.util.Stack;

public class Questao3 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        Stack<String> pilha = new Stack<>();

        char aux;
        String tarefa;
        int menu = -1;

        do {
            System.out.println("\nHOLMES TO DO");
            System.out.print("1 - Inserir tarefa na pilha\r\n" + //
                    "2 - Obter a próxima tarefa da pilha.\r\n" + //
                    "3 - Sair\r\n" + //
                    "\nEscolha uma opção: ");
            menu = in.nextInt();
            in.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("\nInforme a tarefa: ");
                    tarefa = in.nextLine();
                    pilha.add(tarefa);
                    System.out.println("Tarefa adicionada.");
                    break;
                case 2:
                    if (pilha.isEmpty()) {
                        System.out.println("\nNenhuma tarefa presente na pilha.");
                    } else {
                        System.out.print("\nPróxima tarefa: " + pilha.peek());
                    }
                    break;
                case 3:
                    System.out.println("Adeus...");
                    break;
                default:
                    break;
            }
        } while (menu != 3);

    }

}
