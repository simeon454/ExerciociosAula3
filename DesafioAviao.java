package aula3;

public class DesafioAviao {
	
	
	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		aviao1.setAno(2019);
		aviao1.setCompanhia("GOL");
		aviao1.setModelo("Airbus A319-10");
		aviao1.setTamanho(47);
		
		aviao2.setAno(2025);
		aviao2.setCompanhia("Latam");
		aviao2.setModelo("Boeing 777");
		aviao2.setTamanho(68);
		
		aviao3.setAno(2022);
		aviao3.setCompanhia("Azul");
		aviao3.setModelo("A380");
		aviao3.setTamanho(57);
		
		aviao4.setAno(2020);
		aviao4.setCompanhia("Boeing");
		aviao4.setModelo("787 Dreamliner");
		aviao4.setTamanho(63);
		
		System.out.println("-- AVIÃO 1 --");
		System.out.println("Modelo: " + aviao1.getModelo());
		System.out.println("Ano do avião: " + aviao1.getAno());
		System.out.println("Tamanho do avião: " + aviao1.getTamanho() + "m");
		System.out.println("Companhia do avião: " + aviao1.getCompanhia());
		
		System.out.println("-- AVIÃO 2 --");
		System.out.println("Modelo: " + aviao2.getModelo());
		System.out.println("Ano do avião: " + aviao2.getAno());
		System.out.println("Tamanho do avião: " + aviao2.getTamanho() + "m");
		System.out.println("Companhia do avião: " + aviao2.getCompanhia());
		
		System.out.println("-- AVIÃO 3 --");
		System.out.println("Modelo: " + aviao3.getModelo());
		System.out.println("Ano do avião: " + aviao3.getAno());
		System.out.println("Tamanho do avião: " + aviao3.getTamanho() + "m");
		System.out.println("Companhia do avião: " + aviao3.getCompanhia());
		
		System.out.println("-- AVIÃO 4 --");
		System.out.println("Modelo: " + aviao4.getModelo());
		System.out.println("Ano do avião: " + aviao4.getAno());
		System.out.println("Tamanho do avião: " + aviao4.getTamanho() + "m");
		System.out.println("Companhia do avião: " + aviao4.getCompanhia());
		
	}
}