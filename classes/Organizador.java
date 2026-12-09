package classes;

//Pessoa responsável por organizar um evento.
public class Organizador extends Pessoa {
	private String cargo; // Cargo do organizador na empresa
	private String empresa; // Empresa ou instituição que o organizador representa

	// CONSTRUTOR
	public Organizador(String nome, int idade, String email, int idIngresso, String cargo, String empresa) {
		super(nome, idade, email, idIngresso);
		setCargo(cargo);
		setEmpresa(empresa);
	}

	// GETTERS e SETTERS
	public String getCargo() {
		return cargo;
	}

	// Validação Set: o cargo não pode ser vazio
	public void setCargo(String cargo) {
		if (cargo == null || cargo.isBlank()) {
			throw new IllegalArgumentException("O cargo não pode ser vazio.");
		}
		this.cargo = cargo;
	}

	public String getEmpresa() {
		return empresa;
	}

	// Validação Set: a empresa não pode ser vazia
	public void setEmpresa(String empresa) {
		if (empresa == null || empresa.isBlank()) {
			throw new IllegalArgumentException("A empresa não pode ser vazia.");
		}
		this.empresa = empresa;
	}

	// Reaproveita o toString da Pessoa com o super e acrescenta os dados do organizador
	@Override
	public String toString() {
		return "Organizador [" + super.toString() + ", cargo=" + cargo + ", empresa=" + empresa + "]";
	}

	// O equals e o hashCode são herdados de Pessoa (e-mail)
}
