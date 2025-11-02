import java.util.Stack;

public class Questao5 {
    public static void main(String[] args) throws Exception {
        Stack<String> pilha = new Stack<>();

        pilha = criarPilha();

        pilha.add("Escovar os dentes novamente");
        pilha.add("Tomar café");
        pilha.add("Tomar banho");
        pilha.add("Escovar os dentes");
        pilha.add("Acordar");

        pilha.pop();
        pilha.pop();
        pilha.pop();
        pilha.pop();
        pilha.pop();

        if (pilha.isEmpty()) {
            System.out.println("Lista vazia. Tarefas concluidas");
        }

    }

    public static Stack criarPilha() {
        Stack<String> pilha = new Stack<>();
        System.out.println("\nPilha inicializada.");
        return pilha;
    }

}
