package classes;

// Representa um evento (palestra, workshop, show etc.)

public class Evento {
	private int codigo; // Identificador único do evento (usado no equals)
	private String nome; // Nome do evento
	private String categoria; // Categoria do evento (ex.: Palestra, Workshop, Show)
	private int capacidade; // Número máximo de participantes
	private int quantidadeParticipantes; // Quantidade de participantes já inscritos
	private String local; // Local onde o evento acontece
	private double valorIngresso; // Valor do ingresso em reais (0 = gratuito)

	// CONSTRUTORES
	public Evento() {
	}

	// A capacidade vem antes da quantidade, pois a quantidade é validada contra ela
	public Evento(int codigo, String nome, String categoria, int capacidade, int quantidadeParticipantes,
			String local, double valorIngresso) {
		setCodigo(codigo);
		setNome(nome);
		setCategoria(categoria);
		setCapacidade(capacidade);
		setQuantidadeParticipantes(quantidadeParticipantes);
		setLocal(local);
		setValorIngresso(valorIngresso);
	}

	// GETTERS e SETTERS
	public int getCodigo() {
		return codigo;
	}

	// Validação: o código deve ser positivo
	public void setCodigo(int codigo) {
		if (codigo <= 0) {
			throw new IllegalArgumentException("O código deve ser maior que zero.");
		}
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	// Validação Set: o nome não pode ser vazio
	public void setNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O nome do evento não pode ser vazio.");
		}
		this.nome = nome;
	}

	public String getCategoria() {
		return categoria;
	}

	// Validação Set: a categoria não pode ser vazia
	public void setCategoria(String categoria) {
		if (categoria == null || categoria.isBlank()) {
			throw new IllegalArgumentException("A categoria não pode ser vazia.");
		}
		this.categoria = categoria;
	}

	public int getCapacidade() {
		return capacidade;
	}

	// Validação Set: capacidade positiva e nunca menor que o número de inscritos
	public void setCapacidade(int capacidade) {
		if (capacidade <= 0) {
			throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
		}
		if (capacidade < quantidadeParticipantes) {
			throw new IllegalArgumentException("A capacidade não pode ser menor que os " + quantidadeParticipantes + " inscritos atuais.");
		}
		this.capacidade = capacidade;
	}

	public int getQuantidadeParticipantes() {
		return quantidadeParticipantes;
	}

	// Validação Set: a quantidade fica entre 0 e a capacidade
	public void setQuantidadeParticipantes(int quantidadeParticipantes) {
		if (quantidadeParticipantes < 0 || quantidadeParticipantes > capacidade) {
			throw new IllegalArgumentException("Quantidade de participantes inválida.");
		}
		this.quantidadeParticipantes = quantidadeParticipantes;
	}

	public String getLocal() {
		return local;
	}

	// Validação Set: o local não pode ser vazio
	public void setLocal(String local) {
		if (local == null || local.isBlank()) {
			throw new IllegalArgumentException("O local não pode ser vazio.");
		}
		this.local = local;
	}

	public double getValorIngresso() {
		return valorIngresso;
	}

	// Validação Set: o valor não pode ser negativo
	public void setValorIngresso(double valorIngresso) {
		if (valorIngresso < 0 || Double.isNaN(valorIngresso) || Double.isInfinite(valorIngresso)) {
			throw new IllegalArgumentException("O valor do ingresso é inválido.");
		}
		this.valorIngresso = valorIngresso;
	}

	// Retorna quantas vagas ainda estão livres
	public int getVagasDisponiveis() {
		return capacidade - quantidadeParticipantes;
	}

	// REGRA DE NEGÓCIO: a inscrição só é aceita se o evento ainda tiver vagas.
	public void adicionarParticipante() {
		if (quantidadeParticipantes >= capacidade) {
			throw new IllegalStateException("Evento lotado: a capacidade de " + capacidade + " participantes foi atingida.");
		}
		quantidadeParticipantes++;
		System.out.println("Inscrição confirmada! Vagas restantes: " + getVagasDisponiveis());
		
	}

	@Override
	public String toString() {
		return "Evento [codigo=" + codigo + ", nome=" + nome + ", categoria=" + categoria + ", capacidade="
				+ capacidade + ", quantidadeParticipantes=" + quantidadeParticipantes + ", local=" + local
				+ ", valorIngresso=" + valorIngresso + "]";
	}

	// Dois eventos são iguais quando têm o mesmo código
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		
		return codigo == ((Evento) obj).codigo;
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(codigo);
	}
}
