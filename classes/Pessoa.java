package classes;

import java.util.Objects;

// Representa uma pessoa do sistema.

public class Pessoa {
	private String nome; // Nome completo da pessoa
	private int idade; // Idade em anos
	private String email; // E-mail de contato
	private int idIngresso; // Código do evento ao qual a pessoa está ligada (0 = nenhum)

	// CONSTRUTORES
	public Pessoa() {
	}

	public Pessoa(String nome, int idade, String email, int idIngresso) {
		setNome(nome);
		setIdade(idade);
		setEmail(email);
		setIdIngresso(idIngresso);
	}

	// GETTERS e SETTERS
	public String getNome() {
		return nome;
	}

	// Validação: o nome não pode ser vazio
	public void setNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O nome não pode ser vazio.");
		}
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	// Validação: idade entre 0 e 120 anos
	public void setIdade(int idade) {
		if (idade < 0 || idade > 120) {
			throw new IllegalArgumentException("A idade deve estar entre 0 e 120.");
		}
		this.idade = idade;
	}

	public String getEmail() {
		return email;
	}

	// Validação: o e-mail não pode ser vazio
	public void setEmail(String email) {
		if (email == null || email.isBlank()) {
			throw new IllegalArgumentException("E-mail inválido.");
		}
		this.email = email;
	}

	public int getIdIngresso() {
		return idIngresso;
	}

	// Validação: o código do evento não pode ser negativo
	public void setIdIngresso(int idIngresso) {
		if (idIngresso < 0) {
			throw new IllegalArgumentException("O código do ingresso não pode ser negativo.");
		}
		this.idIngresso = idIngresso;
	}

	@Override
	public String toString() {
		return "Pessoa [nome=" + nome + ", idade=" + idade + ", email=" + email + ", idIngresso=" + idIngresso + "]";
	}

	// Não pode ter 2 pessoas com o mesmo e-mail
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;

		Pessoa other = (Pessoa) obj;
		return Objects.equals(email, other.email);
	}

	@Override
	public int hashCode() {
		return Objects.hash(email);
	}
}
