public class Atividade02_ProdutosPromocao {

    public static void analisarProdutos(String[] produtos, int[] estoque) {
        System.out.println("=== PRODUTOS DISPONÍVEIS EM PROMOÇÃO ===");
        for (int i = 0; i < produtos.length; i++) {
            if (estoque[i] > 0) {
                System.out.println("Produto: " + produtos[i] + " | Estoque disponível: " + estoque[i] + " unidades");
            }
        }
    }

    public static void main(String[] args) {
        String[] produtos = {
            "Mouse Gamer RGB",
            "Teclado Mecânico",
            "Headset Surround 7.1",
            "Monitor 24 Polegadas",
            "Webcam Full HD"
        };

        int[] estoque = {15, 0, 8, 0, 12};

        analisarProdutos(produtos, estoque);
    }
}
