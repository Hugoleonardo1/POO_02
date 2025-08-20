package POO_02;

public class ObjetosAnimal {

	public static void main(String[] args) {
		Animal vaca = new Animal();
		Animal bezerro = new Animal();
		Animal cabra = new Animal();
		Animal coelho = new Animal();
		Animal galinha = new Animal();
		Animal cachorro = new Animal();
		
		vaca.setPelagem("Pelagem lisa e brilhante");
		vaca.setEspecie("Especie Gado bovino");
		vaca.setCor("Cor preta e branca");
		vaca.setAltura("1,35cm a 1,55cm");
		
		bezerro.setPelagem("Pelo curto");
		bezerro.setEspecie("Gado bovino");
		bezerro.setCor("Branco a cinza");
		bezerro.setAltura("De 3 a 4 meses, 95cm e 100cm");
		
		cabra.setPelagem("Depende da raça, curta e fina, longa, com pontas e etc");
		cabra.setEspecie("Mamifero ruminate");
		cabra.setCor("Pode variar, branco, preto, vermelho e marrom");
		cabra.setAltura("Varia entre, 41cm a 58cm");
		
		coelho.setPelagem("Grossa e macia");
		coelho.setEspecie("O. cuniculus, coelhos e lebres");
		coelho.setCor("Incluem branco, marrom, cinza e preto");
		coelho.setAltura("Geralmente 30cm a 50cm ");
		
		galinha.setPelagem("Penas");
		galinha.setEspecie("Gallus gallus domesticus");
		galinha.setCor("Variam entre branca, preta, marrom");
		galinha.setAltura("Podem de 38cm a 68cm");
		
		cachorro.setPelagem("Pelos");
		cachorro.setEspecie("Bodercole");
		cachorro.setCor("Marrom, preto, caramelo, breanco, etc");
		cachorro.setAltura("15cm a 110cm");
		
		
		System.out.println("---------------");
		System.out.println(vaca.getPelagem());
		System.out.println(vaca.getEspecie());
		System.out.println(vaca.getCor());
		System.out.println(vaca.getAltura());
		System.out.println(cachorro.correr());
		
		System.out.println("---------------");
		System.out.println(bezerro.getPelagem());
		System.out.println(bezerro.getEspecie());
		System.out.println(bezerro.getCor());
		System.out.println(bezerro.getAltura());
		
		System.out.println("---------------");
		System.out.println(cabra.getPelagem());
		System.out.println(cabra.getEspecie());
		System.out.println(cabra.getCor());
		System.out.println(cabra.getAltura());
		
		System.out.println("---------------");
		System.out.println(coelho.getPelagem());
		System.out.println(coelho.getEspecie());
		System.out.println(coelho.getCor());
		System.out.println(coelho.getAltura());
		
		System.out.println("---------------");
		System.out.println(galinha.getPelagem());
		System.out.println(galinha.getEspecie());
		System.out.println(galinha.getCor());
		System.out.println(galinha.getAltura());
		
		System.out.println("---------------");
		System.out.println(cachorro.getPelagem());
		System.out.println(cachorro.getEspecie());
		System.out.println(cachorro.getCor());
		System.out.println(cachorro.getAltura());
		
		
		

	}

}
