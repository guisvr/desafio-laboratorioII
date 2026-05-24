package Etapa3;

public class Etapa3 {

    public static boolean checkBrackets(Stack stack) {
        if (stack == null) {
            return false;
        }

        return stack.isEmpty();
    }

    public static boolean checkBrackets(String expressao) {
        if (expressao == null) return false;
        StaticStack pilha = new StaticStack(expressao.length());

        for (int i = 0; i < expressao.length(); i++) {
            char caractere = expressao.charAt(i);

            if (caractere == '(' || caractere == '[' || caractere == '{') {
                pilha.push(caractere);
            } else if (caractere == ')' || caractere == ']' || caractere == '}') {
                if (pilha.isEmpty()) return false;
                char topo = (char) pilha.pop();
                if ((caractere == ')' && topo != '(') ||
                        (caractere == ']' && topo != '[') ||
                        (caractere == '}' && topo != '{')) {
                    return false;
                }
            }
        }
        return pilha.isEmpty();
    }
}