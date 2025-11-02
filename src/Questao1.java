import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

public class Questao1 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        Stack<String> livros = new Stack<>();

        char aux;
        int menu = -1;

        do {
            System.out.println("\nGERENCIAMENTO DE LIVROS");
            System.out.print("1 - Inserir na Pilha\r\n" + //
                    "2 - Consultar na Pilha\r\n" + //
                    "3 - Remover na Pilha\r\n" + //
                    "4 - Esvaziar na Pilha\r\n" + //
                    "5 - Sair\r\n" + //
                    "\nEscolha uma opção: ");
            menu = in.nextInt();
            in.nextLine();

            switch (menu) {
                case 1:
                    addLivro(livros);
                    break;
                case 2:

                    if (livros.isEmpty()) {
                        System.out.println("\nPilha vazia!");
                    } else {
                        Iterator<String> interator = livros.iterator();
                        System.out.println("\nLivros presentes na pilha: ");
                        while (interator.hasNext()) {
                            System.out.println(interator.next());
                        }
                    }
                    break;
                case 3:
                    System.out.println("\nDeseja remover o livro: " + livros.peek() + "? (y/n)");
                    aux = in.next().charAt(0);
                    if (aux == 'y') {
                        livros.pop();
                        System.out.println("\nLivro removido com sucesso.");
                    } else {
                        System.out.println("\nRemoção cancelada.");
                    }
                    break;
                case 4:
                    System.out.println("Deseja mesmo esvaziar a pilha? (y/n)");
                    aux = in.next().charAt(0);
                    if (aux == 'y') {
                        livros.clear();
                        System.out.println("\nPilha esvaziada com sucesso.");
                    } else {
                        System.out.println("\nLimpeza da pilha cancelada.");
                    }
                    break;

                case 5:
                    System.out.println("Adeus...");
                    break;
                default:
                    break;
            }
        } while (menu != 5);

    }

    public static void addLivro(Stack<String> livro) {
        Scanner in = new Scanner(System.in);
        int n;
        String nome;

        System.out.print("Quantos livros deseja adicionar? ");
        n = in.nextInt();
        in.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("\nInforme o nome do livro (" + (i + 1) + "/" + n + "): ");
            nome = in.nextLine();
            livro.add(nome);
        }
    }

}
