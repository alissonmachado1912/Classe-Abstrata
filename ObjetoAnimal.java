package classeAbstrata;

public class ObjetoAnimal {

	public static void main(String[] args) {
		Cachorro nero = new Cachorro("Nero", "Pug", "Masculino");
		nero.andar();
		nero.correr();
		nero.dormir();
		nero.acordar();

		System.out.println("-------------------");

		Gato oliver = new Gato("Oliver", "Siâmes", "Masculino");
		oliver.andar();
		oliver.correr();
		oliver.dormir();
		oliver.acordar();
		
		System.out.println("-------------------");

		Leao leo = new Leao("Leao", "Felino", "Masculino");
		leo.andar();
		leo.correr();
		leo.dormir();
		leo.acordar();
		
		System.out.println("-------------------");

		Tigre pantera = new Tigre("Pantera", "Felino", "Masculino");
		pantera.andar();
		pantera.correr();
		pantera.dormir();
		pantera.acordar();
		
		System.out.println("-------------------");

		Lobo husky = new Lobo("Husky", "Cinzenta", "Masculino");
		husky.andar();
		husky.correr();
		husky.dormir();
		husky.acordar();





	}

}
