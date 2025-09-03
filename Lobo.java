package classeAbstrata;

public class Lobo extends Animal {
	public Lobo(String nome, String raca, String sexo) {
		super(nome, raca, sexo);

	}

	@Override
	public void correr() {
		System.out.println("O lobo está correndo");

	}

	@Override
	public void acordar() {
		System.out.println("O lobo está acordando");

	}

	@Override
	public void dormir() {
		System.out.println("O lobo está dormindo");

	}

	@Override
	public void andar() {
		System.out.println("O lobo está andando");

	}

}
