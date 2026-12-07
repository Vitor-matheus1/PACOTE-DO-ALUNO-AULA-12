public class DesafioAvancado_PainelGerencial {

    public static void exibirDeposito(String[][] deposito) {
        System.out.println("=== PAINEL GERENCIAL DE OCUPAÇÃO DO DEPÓSITO ===");
        System.out.println("Legenda: [L] Livre | [O] Ocupado\n");

        for (int linha = 0; linha < deposito.length; linha++) {
            System.out.print("Corredor " + (linha + 1) + ": ");
            for (int coluna = 0; coluna < deposito[linha].length; coluna++) {
                System.out.print("[" + deposito[linha][coluna] + "] ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static int contarLivres(String[][] deposito) {
        int livres = 0;
        for (int linha = 0; linha < deposito.length; linha++) {
            for (int coluna = 0; coluna < deposito[linha].length; coluna++) {
                if (deposito[linha][coluna].equalsIgnoreCase("L")) {
                    livres++;
                }
            }
        }
        return livres;
    }

    public static int contarOcupadas(String[][] deposito) {
        int ocupadas = 0;
        for (int linha = 0; linha < deposito.length; linha++) {
            for (int coluna = 0; coluna < deposito[linha].length; coluna++) {
                if (deposito[linha][coluna].equalsIgnoreCase("O")) {
                    ocupadas++;
                }
            }
        }
        return ocupadas;
    }

    public static void exibirResumo(String[][] deposito) {
        int livres = contarLivres(deposito);
        int ocupadas = contarOcupadas(deposito);
        int totalPosicoes = livres + ocupadas;
        double percentualOcupacao = (totalPosicoes > 0) ? ((double) ocupadas / totalPosicoes) * 100.0 : 0.0;

        System.out.println("=== RELATÓRIO CONSOLIDADO ===");
        System.out.println("POSIÇÕES LIVRES: " + livres);
        System.out.println("POSIÇÕES OCUPADAS: " + ocupadas);
        System.out.printf("OCUPAÇÃO: %.1f%%%n", percentualOcupacao);
    }

    public static void main(String[] args) {
        // Matriz 4x4 com 6 posições livres (L) e 10 ocupadas (O) -> 62.5% de ocupação
        String[][] deposito = {
            {"L", "O", "O", "L"},
            {"O", "O", "L", "O"},
            {"L", "O", "O", "O"},
            {"O", "L", "O", "L"}
        };

        exibirDeposito(deposito);
        exibirResumo(deposito);
    }
}
