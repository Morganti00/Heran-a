package Herança;

public class Principal {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa("João da Silva", "(11) 99999-9999");
		System.out.println("Pessoa:");
		System.out.println("Nome:" + pessoa.getTelefone());

		PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11)99999-9999", "00000-00000", "12.560.340");
		System.out.println("\nPessoa física:");
		System.out.println("Nome:" + pessoaFisica.getNome());
		System.out.println("Telefone:" + pessoaFisica.getCpf());
		System.out.println("CPF:" + pessoaFisica.getCpf());
		System.out.println("RG" + pessoaFisica.getRg());

		PessoaJuridica pessoaJuridica = new PessoaJuridica("Empresa XYZ", "123-560.402", "000000-0000");
		System.out.println("\nPessoa jurídica:");
		System.out.println("Nome:" + pessoaJuridica.getNome());
		System.out.println("Telefone:" + pessoaJuridica.getTelefone());
		System.out.println("CNPJ:" + pessoaJuridica.getCnpj());

	}

}
