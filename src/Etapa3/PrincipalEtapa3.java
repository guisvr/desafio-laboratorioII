package Etapa3;

public class PrincipalEtapa3 {
    public static void main(String[] args) {
        System.out.println("=== Testes Locais da Etapa 3 ===");

        String expCorreta = "{[()()]}";
        String expIncorreta = "{[(])}";

        System.out.println("Expressão " + expCorreta + " está correta? " + Etapa3.checkBrackets(expCorreta));
        System.out.println("Expressão " + expIncorreta + " está correta? " + Etapa3.checkBrackets(expIncorreta));
    }
}