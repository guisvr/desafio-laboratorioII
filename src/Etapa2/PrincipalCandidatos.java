package Etapa2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class PrincipalCandidatos {

    public static void main(String[] args) {
        try {
            List<String> listaNomes = Files.readAllLines(Paths.get("nomes.txt"));
            List<String> listaPartidos = Files.readAllLines(Paths.get("partidos.txt"));

            Random random = new Random();
            int tamanhoArray = random.nextInt(100) + 1;
            Candidato[] candidatos = new Candidato[tamanhoArray];

            for (int i = 0; i < candidatos.length; i++) {
                String nomeSorteado = listaNomes.get(random.nextInt(listaNomes.size()));
                String partidoSorteado = listaPartidos.get(random.nextInt(listaPartidos.size()));
                int votosSorteados = random.nextInt(1001);

                candidatos[i] = new Candidato(nomeSorteado, partidoSorteado, votosSorteados);
            }

            OrdenarCandidatos.ordenaCandidatosPorPartido(candidatos);
            OrdenarCandidatos.ordenaCandidatosPorVotos(candidatos);
            OrdenarCandidatos.ordenaCandidatosPorNome(candidatos);

            System.out.println("=================================================================");
            System.out.println("                      RELATÓRIO DE VOTAÇÃO                       ");
            System.out.println("=================================================================");
            System.out.printf("%-15s\t%-10s\t%s\n", "Nome", "Partido", "Intenções de Votos");
            System.out.println("=================================================================");
            System.out.println("Candidatos ordenados por nome:\n");

            for (Candidato c : candidatos) {
                System.out.println(c);
            }
            System.out.println("=================================================================");

            System.out.println("Primeiro candidato: " + candidatos[0]);
            System.out.println("Último candidato:   " + candidatos[candidatos.length - 1]);
            System.out.println("=================================================================");

            Scanner scanner = new Scanner(System.in);
            System.out.print("Digite um nome para pesquisar: ");
            String nomeBusca = scanner.nextLine();

            int posicao = OrdenarCandidatos.pesquisaBinariaCandidatos(candidatos, nomeBusca);

            if (posicao != -1) {
                System.out.println("[OK] Candidato encontrado na posição " + posicao + ": " + candidatos[posicao]);
            } else {
                System.out.println("[X] Candidato \"" + nomeBusca + "\" não foi encontrado na pesquisa.");
            }

            scanner.close();

        } catch (IOException e) {
            System.out.println("Erro ao ler os arquivos de configuração: " + e.getMessage());
        }
    }
}