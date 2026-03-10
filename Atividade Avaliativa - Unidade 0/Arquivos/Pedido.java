import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pedido {

	/** Quantidade máxima de produtos de um pedido */
	private static final int MAX_PRODUTOS = 10;

	/** Porcentagem de desconto para pagamentos à vista */
	private static final double DESCONTO_PG_A_VISTA = 0.15;

	private ItemDePedido[] pedidos;

	/** Data de criação do pedido */
	private LocalDate dataPedido;

	/** Indica a quantidade total de produtos no pedido até o momento */
	private int quantPedidos = 0;

	/**
	 * Indica a forma de pagamento do pedido sendo: 1, pagamento à vista; 2,
	 * pagamento parcelado
	 */
	private int formaDePagamento;

	/**
	 * Construtor do pedido.
	 * Deve criar o vetor de produtos do pedido,
	 * armazenar a data e a forma de pagamento informadas para o pedido.
	 */
	public Pedido(LocalDate dataPedido, int formaDePagamento) {

		pedidos = new ItemDePedido[MAX_PRODUTOS];
		quantPedidos = 0;
		this.dataPedido = dataPedido;
		this.formaDePagamento = formaDePagamento;
	}

	/**
	 * Inclui um produto neste pedido e aumenta a quantidade de produtos armazenados
	 * no pedido até o momento.
	 * 
	 * @param novo O produto a ser incluído no pedido
	 * @return true/false indicando se a inclusão do produto no pedido foi realizada
	 *         com sucesso.
	 */
	public boolean incluirProduto(ItemDePedido novo) {

		if (quantPedidos < MAX_PRODUTOS) {
			pedidos[quantPedidos++] = novo;
			return true;
		}
		return false;
	}

	/**
	 * Calcula e retorna o valor final do pedido (soma do valor de venda de todos os
	 * produtos do pedido).
	 * Caso a forma de pagamento do pedido seja à vista, aplica o desconto
	 * correspondente.
	 * 
	 * @return Valor final do pedido (double)
	 */
	public double valorFinal() {

		double valorPedido = 0;

		for (int i = 0; i < quantPedidos; i++) {
			valorPedido += pedidos[i].calcularSubtotal();
		}

		if (formaDePagamento == 1) {
			valorPedido = valorPedido * (1.0 - DESCONTO_PG_A_VISTA);
		}

		return valorPedido;
	}

	public void mesclarPedido(Pedido outroPedido) {
		int novosItens = 0;

		for (int i = 0; i < outroPedido.quantPedidos; i++) {
			boolean existe = false;

			for (int j = 0; j < this.quantPedidos; j++) {
				if (this.pedidos[j].equals(outroPedido.pedidos[i])) {
					existe = true;
					break;
				}
			}

			if (!existe) {
				novosItens++;
			}
		}

		if (this.quantPedidos + novosItens > MAX_PRODUTOS) {
			throw new IllegalStateException("Estorou limite");
		}

		for (int i = 0; i < outroPedido.quantPedidos; i++) {

			ItemDePedido itemOutro = outroPedido.pedidos[i];
			boolean existe = false;

			for (int j = 0; j < this.quantPedidos; j++) {

				if (this.pedidos[j].equals(itemOutro)) {

					existe = true;

					int nova_quant = this.pedidos[j].getQuantidade() + itemOutro.getQuantidade();
					this.pedidos[j].setQuantidade(nova_quant);
					double menorPreco = Math.min(this.pedidos[j].getPrecoVenda(), itemOutro.getPrecoVenda());
					this.pedidos[j].setPrecoVenda(menorPreco);

					break;
				}
			}

			if (!existe) {
				this.incluirProduto(itemOutro);
			}
		}

		for (int i = 0; i < outroPedido.quantPedidos; i++) {
			outroPedido.pedidos[i] = null;
		}

		outroPedido.quantPedidos = 0;
	}

	public void imprimirRecibo() {
		double total = 0;

		for (int i = 0; i < quantPedidos; i++) {

			ItemDePedido item = pedidos[i];

			double subtotal = item.calcularSubtotal();

			if (item.getQuantidade() > 10) {
				subtotal = subtotal * 0.95;
			}

			System.out.println("Produto " + item.getProduto().getNome());
			System.out.println("Quantidade " + item.getQuantidade());
			System.out.println("Preço unitário " + String.format("%.2f", item.getPrecoVenda()));
			System.out.println("Subtotal " + String.format("%.2f", subtotal));
			System.out.println("---------------------------");

			total += subtotal;
		}

		System.out.println("total geral " + String.format("%.2f", total));
	}

	/**
	 * Representação, em String, do pedido.
	 * Contém um cabeçalho com sua data e o número de produtos no pedido.
	 * Depois, em cada linha, a descrição de cada produto do pedido.
	 * Ao final, mostra a forma de pagamento, o percentual de desconto (se for o
	 * caso) e o valor a ser pago pelo pedido.
	 * Exemplo:
	 * Data do pedido: 25/08/2025
	 * Pedido com 2 produtos.
	 * Produtos no pedido:
	 * NOME: Iogurte: R$ 8.00
	 * Válido até: 29/08/2025
	 * NOME: Guardanapos: R$ 2.75
	 * Pedido pago à vista. Percentual de desconto: 15,00%
	 * Valor total do pedido: R$ 10.75
	 * 
	 * @return Uma string contendo dados do pedido conforme especificado (cabeçalho,
	 *         detalhes, forma de pagamento,
	 *         percentual de desconto - se for o caso - e valor a pagar)
	 */
	@Override
	public String toString() {

		StringBuilder stringPedido = new StringBuilder();
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		stringPedido.append("Data do pedido:" + formatoData.format(dataPedido) + "\n");

		stringPedido.append("Pedido com " + quantPedidos + " produtos.\n");
		stringPedido.append("Produtos no pedido:\n");
		for (int i = 0; i < quantPedidos; i++) {
			stringPedido.append(pedidos[i].toString() + "\n");
		}

		stringPedido.append("Pedido pago ");
		if (formaDePagamento == 1) {
			stringPedido.append(
					"à vista. Percentual de desconto: " + String.format("%.2f", DESCONTO_PG_A_VISTA * 100) + "%\n");
		} else {
			stringPedido.append("parcelado.\n");
		}

		stringPedido.append("Valor total do pedido: R$ " + String.format("%.2f", valorFinal()));

		return stringPedido.toString();
	}

	/**
	 * Igualdade de pedidos: caso possuam a mesma data.
	 * 
	 * @param obj Outro pedido a ser comparado
	 * @return booleano true/false conforme o parâmetro possua a data igual ou não a
	 *         este pedido.
	 */
	@Override
	public boolean equals(Object obj) {
		Pedido outro = (Pedido) obj;
		return this.dataPedido.equals(outro.dataPedido);
	}
}