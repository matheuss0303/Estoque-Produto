public class Produto {

    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void mostrarAntesVenda() {
        System.out.println("\nProduto: " + nome);
        System.out.printf("Preço: R$ %.2f\n", preco);
        System.out.println("Estoque antes da venda: " + estoque + " unidades");
    }

    public void vender(int quantidadeVendida) {
        if (quantidadeVendida > estoque) {
            System.out.println("Estoque insuficiente para realizar a venda.");
            System.out.println("Estoque atualizado: " + estoque + " unidades");
        } else {
            estoque -= quantidadeVendida;
            System.out.println("Venda realizada: " + quantidadeVendida + " unidades");
            System.out.println("Estoque atualizado: " + estoque + " unidades");
        }
    }
}