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

    /**
     * Gera uma linha de texto a partir dos dados do produto. Preço e margem de
     * lucro vão formatados com 2 casas
     * decimais.
     * 
     * @return Uma string no formato "1; descrição;preçoDeCusto;margemDeLucro"
     */
    @Override
    public String gerarDadosTexto() {
        /*
         * Você deve implementar aqui a lógica que monta a String com os atributos do
         * objeto ProdutoNaoPerecivel,
         * respeitando o formato do arquivo de dados.
         */
        return "";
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
