import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.IllegalFormatCodePointException;
import java.util.List;

public class Labirinto {

    private static final char PAREDE = 'X';
    private static final char CAMINHO_ABERTO = ' ';
    private static final char SAIDA = 'D';
    private static final char CAMINHO_SOLUCAO = '#';

    private char[][] labirinto;

    public void criarLabirinto(String filename) {
        try {
            List<String> linhas = Files.readAllLines(Paths.get(filename));

            int totalLinhas = linhas.size();
            int totalColunas = linhas.get(0).length();

            this.labirinto = new char[totalLinhas][totalColunas];

            for (int i = 0; i < totalLinhas; i++) {
                String linhaAtual = linhas.get(i);
                for (int j = 0; j < totalColunas; j++) {
                    if (j < linhaAtual.length()) {
                        this.labirinto[i][j] = linhaAtual.charAt(j);
                    }else{
                        if (i >= totalLinhas - 2) {
                            this.labirinto[i][j] = CAMINHO_ABERTO;
                        }else{
                            this.labirinto[i][j] = PAREDE;
                        }
                    }
                }
            }
            System.out.println("Labirinto carregado!");
        } catch (IOException e) {
            System.out.println("Erro ao criar Labirinto: " + e.getMessage());
        }
    }

    private boolean resolverLabirinto(int linha, int coluna) {
        if (linha < 0 || linha >= labirinto.length || coluna < 0 || coluna >= labirinto[0].length) {
            return false;
        }
        if (labirinto[linha][coluna] == SAIDA) {
            return true;
        }
        if (labirinto[linha][coluna] == PAREDE || labirinto[linha][coluna] == CAMINHO_SOLUCAO) {
            return false;
        }

        labirinto[linha][coluna] = CAMINHO_SOLUCAO;

        if (resolverLabirinto(linha + 1, coluna) || resolverLabirinto(linha - 1, coluna) || resolverLabirinto(linha, coluna + 1) || resolverLabirinto(linha, coluna - 1)){
            return true;
        }
        labirinto[linha][coluna] = CAMINHO_ABERTO;

        return false;
    }

    public boolean percorreLabirinto() {
        return resolverLabirinto(0, 0);
    }

    public void imprimeLabirinto() {
        for (int i = 0; i < labirinto.length; i++) {
            for (int j = 0; j < labirinto[i].length; j++) {
                System.out.print(labirinto[i][j]);
            }
            System.out.println(); // Pula de linha ao terminar cada linha do labirinto
        }
    }
}