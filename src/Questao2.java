import java.util.Scanner;
import java.util.Stack;

public class Questao2 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);

        String text, textLimpo;
        int metade1, startIndex;
        boolean ehPalindromo;

        Stack<Character> pilha = new Stack<>();

        System.out.println("VERIFICAÇÃO DE PALINDROMO");
        System.out.println("\nQual palavra/frase deseja verificar?");
        text = in.nextLine();
        textLimpo = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        metade1 = textLimpo.length() / 2;
        System.out.println(metade1);
        for (int i = 0; i < metade1; i++) {
            pilha.add(textLimpo.charAt(i));
            System.out.println(textLimpo.charAt(i));
        }

        startIndex = (textLimpo.length() % 2 == 0) ? metade1 : metade1 + 1;

        ehPalindromo = true;
        for (int i = startIndex; i < textLimpo.length(); i++) {
            if (pilha.isEmpty() || pilha.pop() != textLimpo.charAt(i)) {
                ehPalindromo = false;
                break;
            }
        }

        System.out.println(
                (ehPalindromo) ? "\"" + text + "\" é um palíndromo!" : "\"" + text + "\" não é um palíndromo.");
                
    }

}
