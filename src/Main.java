import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Produto: ");
        String nome = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Estoque inicial: ");
        int estoque = sc.nextInt();

        System.out.print("Quantidade vendida: ");
        int vendida = sc.nextInt();

        Produto produto = new Produto(nome, preco, estoque);

        produto.mostrarAntesVenda();
        produto.vender(vendida);

        sc.close();
    }
}