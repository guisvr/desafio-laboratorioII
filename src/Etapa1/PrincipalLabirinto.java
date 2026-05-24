package Etapa1;

public class PrincipalLabirinto {
    public static void main(String[] args) {
        Labirinto lab = new Labirinto();

        lab.criaLabirinto("labirinto.txt");

        System.out.println("---LABIRINTO---");
        lab.imprimeLabirinto();

        System.out.println("Buscando saída...");
        boolean encontrou = lab.percorreLabirinto();

        if (encontrou) {
            System.out.println("Solução encontrada");
        }else{
            System.out.println("Não foi possível encontrar a saída");
        }
        lab.imprimeLabirinto();
    }
}
