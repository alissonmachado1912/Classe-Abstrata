package classeAbstrata;

public abstract class Animal {
	private String nome;
	private String raca;
	private String sexo;

	public Animal(String sexo, String raca, String nome) {
		this.sexo = nome;
		this.raca = raca;
		this.sexo = sexo;

	}

	public abstract void dormir();

	public abstract void correr();

	public abstract void acordar();

	public abstract void andar();
}