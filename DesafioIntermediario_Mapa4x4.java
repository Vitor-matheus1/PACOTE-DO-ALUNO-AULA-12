public class DesafioIntermediario_Mapa4x4 {

    public static void exibirDeposito(String[][] deposito) {
        System.out.println("=== CENTRO DE DISTRIBUIÇÃO TECHSTORE (4x4) ===");
        System.out.println("Legenda: [L] Livre | [O] Ocupada\n");

        for (int linha = 0; linha < deposito.length; linha++) {
            System.out.print("Corredor " + (linha + 1) + ": ");
            for (int coluna = 0; coluna < deposito[linha].length; coluna++) {
                System.out.print("[" + deposito[linha][coluna] + "] ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        String[][] centroDistribuicao = {
            {"L", "O", "O", "L"},
            {"O", "O", "L", "O"},
            {"L", "O", "O", "O"},
            {"O", "L", "O", "L"}
        };

        exibirDeposito(centroDistribuicao);
    }
}
