import java.util.Scanner;
import java.util.Stack;

public class Questao4 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        Stack<String> pilha = new Stack<>();

        int menu = -1;

        pilha = inicializarPilha();
        do {
            System.out.println("\nPAGINAS DA WEB VISITADAS");
            System.out.print("1 - Adicionar dados na pilha\r\n" + //
                    "2 - Remover último item da pilha\r\n" + //
                    "3 - Sair\r\n" + //
                    "\nEscolha uma opção: ");
            menu = in.nextInt();
            in.nextLine();

            switch (menu) {
                case 1:
                    push(pilha);
                    break;
                case 2:
                    pop(pilha);
                    break;
                case 3:
                    System.out.println("Adeus...");
                    break;
                default:
                    break;
            }
        } while (menu != 3);

    }

    public static Stack inicializarPilha() {
        Stack<String> pilha = new Stack<>();
        System.out.println("\nPilha inicializada.");
        return pilha;
    }

    public static void push(Stack<String> pilha) {
        Scanner in = new Scanner(System.in);

        String web;
        System.out.print("\nInforme a página da Web que foi visitada: ");
        web = in.nextLine();
        pilha.push(web);
        System.out.println("Página inserida na pilha.");
    }

    public static void pop(Stack<String> pilha) {
        if (pilha.isEmpty()) {
            System.out.println("\nPilha vazia.");
        } else {
            pilha.pop();
            System.out.println("\nÚltimo item adicionado removido.");
        }
    }

}
