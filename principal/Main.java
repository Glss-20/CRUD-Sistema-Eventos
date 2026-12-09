package principal;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

import classes.Evento;
import classes.Organizador;
import classes.Pessoa;

// Classe principal: contém o menu e o CRUD de eventos. Os dados ficam no arquivo eventos.txt e participantes.txt
public class Main {
	static Scanner teclado = new Scanner(System.in); // Leitura do teclado
	static ArrayList<Evento> eventos = new ArrayList<>(); // Eventos cadastrados 
	static ArrayList<Organizador> organizadores = new ArrayList<>(); // Organizador de cada evento

	public static void main(String[] args) {
		carregarDados();
		int opcao;
		do {
			mostrarMenu();
			opcao = lerInteiro("Escolha uma opção: ");
			switch (opcao) {
			case 1:
				cadastrarEvento();
				break;
			case 2:
				listarEventos();
				break;
			case 3:
				atualizarEvento();
				break;
			case 4:
				removerEvento();
				break;
			case 5:
				fazerInscricao();
				break;
			case 0:
				break;
			default:
				System.out.println("Opção inválida.");
			}
		} while (opcao != 0);
		salvarDados();
		System.out.println("Dados salvos. Programa finalizado!");
	}

	// Mostra as opções do menu principal
	static void mostrarMenu() {
		System.out.println("\n===== SISTEMA DE EVENTOS E INSCRIÇÕES =====");
		System.out.println("[1] Cadastrar evento");
		System.out.println("[2] Listar eventos");
		System.out.println("[3] Atualizar evento");
		System.out.println("[4] Remover evento");
		System.out.println("[5] Fazer inscricao");
		System.out.println("[0] Salvar e sair");
	}

	// CREATE: cadastra um evento junto com o seu organizador
	static void cadastrarEvento() {
		System.out.println("\n== CADASTRAR EVENTO ==");
		// Código = código do último evento + 1 (a lista fica sempre em ordem crescente)
		int codigo = eventos.isEmpty() ? 1 : eventos.get(eventos.size() - 1).getCodigo() + 1;
		String nome = lerTexto("Nome do evento: ");
		String categoria = lerTexto("Categoria: ");
		String local = lerTexto("Local: ");
		int capacidade = lerInteiro("Capacidade: ");
		double valor = lerDecimal("Valor do ingresso (R$): ");
		
		System.out.println("-- Dados do organizador --");
		String orgNome = lerTexto("Nome: ");
		int orgIdade = lerInteiro("Idade: ");
		String orgEmail = lerTexto("E-mail: ");
		String orgCargo = lerTexto("Cargo: ");
		String orgEmpresa = lerTexto("Empresa: ");

		try {
			// As próprias classes validam os dados e lançam exceção se algo estiver errado
			Evento evento = new Evento(codigo, nome, categoria, capacidade, 0, local, valor);
			// O idIngresso do organizador guarda o código do evento dele
			Organizador org = new Organizador(orgNome, orgIdade, orgEmail, codigo, orgCargo, orgEmpresa);
			eventos.add(evento);
			organizadores.add(org);
			salvarDados();
			System.out.println("Evento cadastrado com sucesso! Código: " + codigo);
		} catch (IllegalArgumentException erro) {
			System.out.println("Erro ao cadastrar: " + erro.getMessage());
		}
	}

	// READ: mostra todos os eventos com o organizador e as vagas
	static void listarEventos() {
		System.out.println("\n== LISTA DE EVENTOS ==");
		if (eventos.isEmpty()) {
			System.out.println("Nenhum evento cadastrado.");
		}
		for (int posicao = 0; posicao < eventos.size(); posicao++) {
			Evento evento = eventos.get(posicao);
			Organizador organizador = organizadores.get(posicao);
			System.out.printf("[%d] %s (%s) | Local: %s | Vagas: %d/%d | R$ %.2f%n", evento.getCodigo(), evento.getNome(),
					evento.getCategoria(), evento.getLocal(), evento.getQuantidadeParticipantes(), evento.getCapacidade(),
					evento.getValorIngresso());
			System.out.println("Organizador: " + organizador.getNome() + " (" + organizador.getCargo() + ", " + organizador.getEmpresa() + ")");
		}
	}

	// UPDATE: altera dados do evento ou inscreve um participante
	static void atualizarEvento() {
		System.out.println("\n== ATUALIZAR EVENTO ==");
		int posicao = buscarPosicao(lerInteiro("Código do evento: "));
		if (posicao == -1) {
			System.out.println("Evento não encontrado.");
			return;
		}
		Evento evento = eventos.get(posicao);
		System.out.println("Evento: " + evento.getNome());
		System.out.println("[1] Alterar nome");
		System.out.println("[2] Alterar local");
		System.out.println("[3] Alterar valor do ingresso");
		System.out.println("[4] Registrar inscrição (ocupa 1 vaga)");
		System.out.println("[0] Cancelar");
		try {
			switch (lerInteiro("Opção: ")) {
			case 1:
				evento.setNome(lerTexto("Novo nome: "));
				break;
			case 2:
				evento.setLocal(lerTexto("Novo local: "));
				break;
			case 3:
				evento.setValorIngresso(lerDecimal("Novo valor (R$): "));
				break;
			case 4:
				// REGRA DE NEGÓCIO: a classe Evento recusa a inscrição se estiver lotado
				evento.adicionarParticipante();
				break;
			default:
				return;
			}
			salvarDados();
			System.out.println("Evento atualizado com sucesso!");
		} catch (IllegalArgumentException | IllegalStateException erro) {
			System.out.println("Não foi possível concluir: " + erro.getMessage());
		}
	}

	// DELETE: remove o evento (e o organizador dele) depois de confirmar
	static void removerEvento() {
		System.out.println("\n== REMOVER EVENTO ==");
		int posicao = buscarPosicao(lerInteiro("Código do evento: "));
		if (posicao == -1) {
			System.out.println("Evento não encontrado.");
			return;
		}
		Evento evento = eventos.get(posicao);
		System.out.println("Evento: " + evento.getNome());
		if (lerTexto("Tem certeza que deseja remover? (S/N): ").equalsIgnoreCase("S")) {
			eventos.remove(posicao);
			organizadores.remove(posicao);
			salvarDados();
			System.out.println("Evento removido com sucesso!");
		} else {
			System.out.println("Remoção cancelada.");
		}
	}

	// Opção 5 - Cadastra um participante: cria uma Pessoa e acrescenta uma linha no participantes.txt
	static void fazerInscricao() {
		System.out.println("\n== CADASTRAR PARTICIPANTE ==");
		String nome = lerTexto("Nome: ");
		int idade = lerInteiro("Idade: ");
		String email = lerTexto("E-mail: ");
		try {
			Pessoa pessoa = new Pessoa(nome, idade, email, 0);
			// O 'true' no FileWriter acrescenta no final do arquivo, sem apagar o que já existe
			try (PrintWriter arquivo = new PrintWriter(new FileWriter("participantes.txt", true))) {
				arquivo.println(pessoa.getNome() + "-" + pessoa.getIdade() + "-" + pessoa.getEmail() + "-"
						+ pessoa.getIdIngresso());
			}
			System.out.println("Participante cadastrado com sucesso!");
		} catch (IllegalArgumentException erro) {
			System.out.println("Erro ao cadastrar: " + erro.getMessage());
		} catch (Exception erro) {
			System.out.println("Erro ao salvar o arquivo: " + erro.getMessage());
		}
	}

	// Pega a lista de eventos e olha o codigo de todos os eventos para ver se bate com o que o user digitou (-1 se não existir)
	static int buscarPosicao(int codigo) {
		for (int posicao = 0; posicao < eventos.size(); posicao++) {
			if (eventos.get(posicao).getCodigo() == codigo) { // getCodigo vê se existe um evento com o código 
				return posicao;
			}
		}
		return -1;
	}

	// Lê o arquivo ao iniciar e recria os objetos; cada linha é dividida com split no '-'
	static void carregarDados() {
		try (Scanner arquivo = new Scanner(new FileReader("eventos.txt"))) {
			while (arquivo.hasNextLine()) { // loop continua enquanto houver linha para ser lida
				String[] campos = arquivo.nextLine().split("-"); // pega uma linha do arquivo e cada "campo" vira um atributo do evento
				int codigo = Integer.parseInt(campos[0]); // O codigo o evento não muda
				eventos.add(new Evento(codigo, campos[1], campos[2], Integer.parseInt(campos[3]), Integer.parseInt(campos[4]), campos[5],
						Double.parseDouble(campos[6])));
				organizadores.add(new Organizador(campos[7], Integer.parseInt(campos[8]), campos[9], codigo, campos[10], campos[11]));
			}
		} catch (Exception erro) {
			// Na primeira execução o arquivo ainda não existe, então começa vazio
			System.out.println("Nenhum dado anterior carregado.");
		}
	}

	// Regrava o arquivo inteiro com o estado atual, campos separados por '-'
	static void salvarDados() {
		try (PrintWriter arquivo = new PrintWriter(new FileWriter("eventos.txt"))) {
			for (int posicao = 0; posicao < eventos.size(); posicao++) {
				Evento evento = eventos.get(posicao);
				Organizador organizador = organizadores.get(posicao);
				arquivo.println(evento.getCodigo() + "-" + evento.getNome() + "-" + evento.getCategoria() + "-" + evento.getCapacidade()
						+ "-" + evento.getQuantidadeParticipantes() + "-" + evento.getLocal() + "-" + evento.getValorIngresso() + "-"
						+ organizador.getNome() + "-" + organizador.getIdade() + "-" + organizador.getEmail() + "-" + organizador.getCargo() + "-"
						+ organizador.getEmpresa());
			}
		} catch (Exception erro) {
			System.out.println("Erro ao salvar o arquivo: " + erro.getMessage());
		}
	}

	// Lê um texto; o '-' é trocado por espaço, pois ele separa os campos no arquivo
	static String lerTexto(String mensagem) {
		System.out.print(mensagem);
		return teclado.nextLine().trim().replace("-", " ");
	}

	// Lê um inteiro, repetindo a pergunta se o usuário não digitar um número
	static int lerInteiro(String mensagem) {
		while (true) {
			try {
				return Integer.parseInt(lerTexto(mensagem));
			} catch (NumberFormatException erro) {
				System.out.println("Digite apenas números inteiros.");
			}
		}
	}

	// Lê um decimal, aceitando vírgula ou ponto
	static double lerDecimal(String mensagem) {
		while (true) {
			try {
				return Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
			} catch (NumberFormatException erro) {
				System.out.println("Valor inválido. Digite um número, ex.: 25,00");
			}
		}
	}
}
