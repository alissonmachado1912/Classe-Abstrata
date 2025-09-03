package classeAbstrata;

public class Gato extends Animal {
	public Gato(String nome, String raca, String sexo) {
		super(nome, raca, sexo);

	}

	@Override
	public void correr() {
		System.out.println("O gato está correndo");

	}

	@Override
	public void acordar() {
		System.out.println("O gato está acordando");

	}

	@Override
	public void dormir() {
		System.out.println("O gato está dormindo");

	}

	@Override
	public void andar() {
		System.out.println("O gato está andar");

	}
}


