import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ProdutoPerecivel extends Produto {
    private static final double DESCONTO = 0.25;
    private static final int PRAZO_DESCONTO = 7;
    private LocalDate dataDeValidade;

    public ProdutoPerecivel(String desc, double precoCusto, double margemLucro, LocalDate validade) {
        super(desc, precoCusto, margemLucro);
        if (dataDeValidade.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("O produto está vencido");

        dataDeValidade = validade;
    }

    @Override
    public double valorVenda() {
        long diasParaVencer = ChronoUnit.DAYS.between(LocalDate.now(), dataDeValidade);
        double desconto = 0;
        if (diasParaVencer >= 0 && diasParaVencer <= PRAZO_DESCONTO)
            desconto = DESCONTO;

        return (precoCusto * (1 + margemLucro)) * (1 - desconto);
    }

    /**
     * Gera uma linha de texto a partir dos dados do produto. Preço e margem de
     * lucro vão formatados com 2 casas
     * decimais.
     * Data de validade vai no formato dd/mm/aaaa
     * 
     * @return Uma string no formato "2;
     *         descrição;preçoDeCusto;margemDeLucro;dataDeValidade"
     */
    @Override
    public String gerarDadosTexto() {
        /*
         * Você deve implementar aqui a lógica que monta a String com os atributos do
         * objeto ProdutoPerecivel,
         * respeitando o formato do arquivo de dados.
         */
        return "";
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat nf = NumberFormat.getCurrencyInstance();

        long diasParaVencer = ChronoUnit.DAYS.between(LocalDate.now(), dataDeValidade);

        return "Produto Perecível\n" +
                "Preço de Custo: " + nf.format(precoCusto) + "\n" +
                "Margem de Lucro: " + (margemLucro * 100) + "%\n" +
                "Data de Validade: " + dataDeValidade.format(formatter) + "\n" +
                "Dias para vencer: " + diasParaVencer + "\n" +
                "Valor de Venda: " + nf.format(valorVenda());
    }
}