package POO_02;

public class ObjetosAviao {

	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();

		aviao1.setModelo("Airbus A320");
		aviao1.setNome_dos_passageiros("João, Maria, Pedro, Alisson");
		aviao1.setN_de_passageiros(100);
		aviao1.setComprimento("37,57 metros");
		
		aviao2.setModelo("Airbus A380");
		aviao2.setNome_dos_passageiros("Hugo, Pietro, Luan, Victor");
		aviao2.setN_de_passageiros(80);
		aviao2.setComprimento("73 metros");
		
		System.out.println("----------------");
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getNome_dos_passageiros());
		System.out.println(aviao1.getN_de_passageiros());
		System.out.println(aviao1.getComprimento());
		
		System.out.println("----------------");
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getNome_dos_passageiros());
		System.out.println(aviao2.getN_de_passageiros());
		System.out.println(aviao2.getComprimento());
		
		
		
	}
	

}
