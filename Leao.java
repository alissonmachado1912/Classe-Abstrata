package classeAbstrata;

public class Leao extends Animal {
	public Leao(String nome, String raca, String sexo) {
		super(nome, raca, sexo);

	}

	@Override
	public void correr() {
		System.out.println("O leão está correndo");

	}

	@Override
	public void acordar() {
		System.out.println("O leão está acordando");

	}

	@Override
	public void dormir() {
		System.out.println("O leão está dormindo");

	}

	@Override
	public void andar() {
		System.out.println("O leão está andando");

	}
}
