package aula3;
import java.util.Scanner;
public class ObjetoPessoa {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Pessoa pessoa1= new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		System.out.println("escolha um nome");
		pessoa1.setNome(ler.next());
		pessoa1.setIdade(63);
		pessoa1.setEndereço("Rio de janeiro, BRA");
		pessoa1.setProfissao("Jogador");
		pessoa1.setCpf(6677842);
		pessoa1.setRg(1111);
		pessoa2.setNome("Neymar");
		pessoa2.setIdade(38);
		pessoa2.setEndereço("São Paulo, BRA");
		pessoa2.setProfissao("Jogador de Volei");
		pessoa2.setCpf(8484774);
		pessoa2.setRg(83839);
		System.out.println(pessoa1.nome);
		System.out.println(pessoa1.idade);
		System.out.println(pessoa1.endereço);
		System.out.println(pessoa1.profissao);
		System.out.println();
		System.out.println(pessoa2.nome);
		System.out.println(pessoa2.idade);
		System.out.println(pessoa2.endereço);
		System.out.println(pessoa2.profissao);
		}
		}
