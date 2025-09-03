package classeAbstrata;

public class Cachorro extends Animal {
	public Cachorro(String nome, String raca, String sexo) {
		super(nome, raca, sexo);

	}

	@Override
	public void correr() {
		System.out.println("O cachorro está correndo");

	}

	@Override
	public void acordar() {
		System.out.println("O cachorro está acordando");

	}

	@Override
	public void dormir() {
		System.out.println("O cachorro está dormir");

	}

	@Override
	public void andar() {
		System.out.println("O cachorro está andar");

	}
}
