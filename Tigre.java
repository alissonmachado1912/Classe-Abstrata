package classeAbstrata;

public class Tigre extends Animal {
	public Tigre(String nome, String raca, String sexo) {
		super(nome, raca, sexo);

	}

	@Override
	public void correr() {
		System.out.println("O tigre está correndo");

	}

	@Override
	public void acordar() {
		System.out.println("O tigre está acordando");

	}

	@Override
	public void dormir() {
		System.out.println("O tigre está dormindo");

	}

	@Override
	public void andar() {
		System.out.println("O tigre está andando");

	}
}
