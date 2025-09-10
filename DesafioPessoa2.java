package aula3;

public class DesafioPessoa2 {
public static void main(String[] args) {
		
	Pessoa2 pessoa1 = new Pessoa2();
    Pessoa2 pessoa2 = new Pessoa2();

    pessoa1.setId(5490);
    pessoa1.setNome("Gabriel Simon");
    pessoa1.setCpf("190-190-190.09");
    pessoa1.setRg("4394948485");
    pessoa1.setTelefone("15 995848949");

    pessoa2.setId(3454);
    pessoa2.setNome("Juliano");
    pessoa2.setCpf("485-485-485.60");
    pessoa2.setRg("2824548490");
    pessoa2.setTelefone("15 996499020");

    System.out.println("\n-- SISTEMA DE CLIENTES --");
    
    System.out.println("\n----- PRIMEIRO CLIENTE -----");
    System.out.println("Nome do Cliente: " + pessoa1.getNome());
    System.out.println("CPF: " + pessoa1.getCpf());
    System.out.println("ID do Cliente: " + pessoa1.getId());
    System.out.println("Telefone do Cliente: " + pessoa1.getTelefone());
    System.out.println("Registro Geral: " + pessoa1.getRg());

    System.out.println("\n----- SEGUNDO CLIENTE -----");
    System.out.println("Nome do Cliente: " + pessoa2.getNome());
    System.out.println("CPF: " + pessoa2.getCpf());
    System.out.println("ID do Cliente: " + pessoa2.getId());
    System.out.println("Telefone do Cliente: " + pessoa2.getTelefone());
    System.out.println("Registro Geral: " + pessoa2.getRg());
}
}