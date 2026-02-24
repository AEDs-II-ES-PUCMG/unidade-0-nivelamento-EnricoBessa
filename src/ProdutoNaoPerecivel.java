import java.text.NumberFormat;

public class ProdutoNaoPerecivel extends Produto {

    public ProdutoNaoPerecivel(String desc, double precoCusto, double margemLucro) {
        super(desc, precoCusto, margemLucro);
        // TODO Auto-generated constructor stub
    }

    public ProdutoNaoPerecivel(String desc, double precoCusto) {
        super(desc, precoCusto);
        // TODO Auto-generated constructor stub
    }

    @Override
    public double valorVenda() {
        return (precoCusto * (1.0 + margemLucro));
    }

    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance();

        return "Produto Não Perecível\n" +
                "Preço de Custo: " + nf.format(precoCusto) + "\n" +
                "Margem de Lucro: " + (margemLucro * 100) + "%\n" +
                "Valor de Venda: " + nf.format(valorVenda());
    }
}
