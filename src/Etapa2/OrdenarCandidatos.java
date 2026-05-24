package Etapa2;

public class OrdenarCandidatos {

    public static void ordenaCandidatosPorNome(Candidato[] candidatos){
        for(int i = 1; i < candidatos.length; i++){
            Candidato chave = candidatos[i];
            int j = i - 1;

            while (j >= 0 && candidatos[j].getNome().compareTo(chave.getNome()) < 0){
                candidatos[j + 1] = candidatos[j];
                j--;
            }
            candidatos[j + 1] = chave;
        }
    }
    public static void ordenaCandidatosPorVotos(Candidato[] candidatos){
        for(int i = 1; i < candidatos.length; i++){
            Candidato chave = candidatos[i];
            int j = i - 1;

            while (j >= 0 && candidatos[j].getIntencoesVotos() < chave.getIntencoesVotos()){
                candidatos[j + 1] = candidatos[j];
                j--;
            }
            candidatos[j + 1] = chave;
        }
    }
    public static void ordenaCandidatosPorPartido(Candidato[] candidatos){
        for(int i = 1; i < candidatos.length; i++){
            Candidato chave = candidatos[i];
            int j = i - 1;

            while (j >= 0 && candidatos[j].getPartido().compareTo(chave.getPartido()) > 0 ){
                candidatos[j + 1] = candidatos[j];
                j--;
            }
            candidatos[j + 1] = chave;
        }
    }
    public static int pesquisaBinariaCandidatos(Candidato[] candidatos, String nomePesquisado) {
        int inicio = 0;
        int fim = candidatos.length - 1;
        String nomeBuscaLimpo = nomePesquisado.trim();

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            String nomeCandidatoLimpo = candidatos[meio].getNome().trim();

            int comparacao = nomeCandidatoLimpo.compareToIgnoreCase(nomeBuscaLimpo);

            if (comparacao == 0) {
                while (meio > 0 && candidatos[meio - 1].getNome().trim().equalsIgnoreCase(nomeBuscaLimpo)) {
                    meio--;
                }
                return meio;
            } else if (comparacao < 0) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        for (int i = 0; i < candidatos.length; i++) {
            if (candidatos[i].getNome().trim().equalsIgnoreCase(nomeBuscaLimpo)) {
                return i;
            }
        }

        return -1;
    }
}
