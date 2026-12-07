public class Atividade03_MapeamentoDeposito {

    public static void exibirDeposito(String[][] deposito) {
        System.out.println("=== MAPA DO DEPÓSITO (3x3) ===");
        System.out.println("Legenda: [L] Livre | [O] Ocupado\n");

        for (int linha = 0; linha < deposito.length; linha++) {
            System.out.print("Corredor " + (linha + 1) + ": ");
            for (int coluna = 0; coluna < deposito[linha].length; coluna++) {
                System.out.print("[" + deposito[linha][coluna] + "] ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        String[][] deposito = {
            {"L", "O", "L"},
            {"O", "O", "L"},
            {"L", "L", "O"}
        };

        exibirDeposito(deposito);
    }
}
