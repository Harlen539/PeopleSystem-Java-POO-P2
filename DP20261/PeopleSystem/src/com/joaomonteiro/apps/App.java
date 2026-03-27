package com.joaomonteiro.apps;

import com.joaomonteiro.auxiliares.Endereco;
import com.joaomonteiro.auxiliares.Telefone;
import com.joaomonteiro.model.Cliente;
import com.joaomonteiro.model.Funcionario;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

public class App {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        System.out.println("========== SISTEMA DE GESTAO DE PESSOAS ==========\n");

        System.out.println("--- FUNCIONARIOS ---");

        Funcionario func1 = new Funcionario();
        func1.setNome("Joao Silva");
        func1.setDatanasc(LocalDate.of(1985, 5, 15));

        Endereco enderecoFunc1 = new Endereco();
        enderecoFunc1.setLogradouro("Rua das Flores");
        enderecoFunc1.setNumero(120);
        enderecoFunc1.setBairro("Centro");
        enderecoFunc1.setCidade("Sao Paulo");
        enderecoFunc1.setEstado("SP");
        enderecoFunc1.setCep("01000-000");
        enderecoFunc1.setComplemento("Apto 45");
        func1.setEndereco(enderecoFunc1);

        func1.adicionarTelefone(new Telefone("11", "99999-9999", "Celular"));
        func1.adicionarTelefone(new Telefone("11", "3333-4444", "Residencial"));
        func1.setMatricula(1001);
        func1.setSalario(3500.00);
        func1.setDataADM(LocalDate.of(2020, 1, 1));
        func1.setCargo("Desenvolvedor Java");

        exibirFuncionario(func1);

        System.out.println("Aplicando reajuste de 15%...");
        func1.reajustarSalario(15);
        System.out.println("Novo salario: R$ " + String.format("%.2f", func1.getSalario()));

        System.out.println("Promovendo para gerente...");
        func1.promover("Gerente de Projetos");
        System.out.println("Novo cargo: " + func1.getCargo() + "\n");

        Funcionario func2 = new Funcionario();
        func2.setNome("Maria Santos");
        func2.setDatanasc(LocalDate.of(1990, 3, 20));

        Endereco enderecoFunc2 = new Endereco();
        enderecoFunc2.setLogradouro("Avenida Brasil");
        enderecoFunc2.setNumero(850);
        enderecoFunc2.setBairro("Jardins");
        enderecoFunc2.setCidade("Rio de Janeiro");
        enderecoFunc2.setEstado("RJ");
        enderecoFunc2.setCep("22000-100");
        enderecoFunc2.setComplemento("Bloco B");
        func2.setEndereco(enderecoFunc2);

        func2.adicionarTelefone(new Telefone("21", "98888-8888", "Celular"));
        func2.adicionarTelefone(new Telefone("21", "4002-8922", "Comercial"));
        func2.setMatricula(1002);
        func2.setSalario(2800.00);
        func2.setDataADM(LocalDate.of(2021, 6, 15));
        func2.setCargo("Analista de Sistemas");

        exibirFuncionario(func2);

        func2.reajustarSalario(10);
        System.out.println("Reajuste aplicado. Novo salario: R$ " + String.format("%.2f", func2.getSalario()) + "\n");

        System.out.println("--- CLIENTES ---");

        Cliente cliente1 = new Cliente();
        cliente1.setNome("Pedro Oliveira");
        cliente1.setDatanasc(LocalDate.of(1992, 12, 10));

        Endereco enderecoCliente1 = new Endereco();
        enderecoCliente1.setLogradouro("Rua A");
        enderecoCliente1.setNumero(45);
        enderecoCliente1.setBairro("Savassi");
        enderecoCliente1.setCidade("Belo Horizonte");
        enderecoCliente1.setEstado("MG");
        enderecoCliente1.setCep("30110-000");
        enderecoCliente1.setComplemento("Casa");
        cliente1.setEndereco(enderecoCliente1);

        cliente1.adicionarTelefone(new Telefone("31", "97777-7777", "WhatsApp"));
        cliente1.adicionarTelefone(new Telefone("31", "3222-1111", "Residencial"));
        cliente1.setCodigo("CLI-001");
        cliente1.setProfissao("Engenheiro Civil");

        exibirCliente(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setNome("Ana Costa");
        cliente2.setDatanasc(LocalDate.of(1988, 7, 25));

        Endereco enderecoCliente2 = new Endereco();
        enderecoCliente2.setLogradouro("Av. D");
        enderecoCliente2.setNumero(321);
        enderecoCliente2.setBairro("Centro");
        enderecoCliente2.setCidade("Curitiba");
        enderecoCliente2.setEstado("PR");
        enderecoCliente2.setCep("45678-901");
        enderecoCliente2.setComplemento("Sala 12");
        cliente2.setEndereco(enderecoCliente2);

        cliente2.adicionarTelefone(new Telefone("41", "96666-6666", "Comercial"));
        cliente2.adicionarTelefone(new Telefone("41", "98888-1212", "Celular"));
        cliente2.setCodigo("CLI-002");
        cliente2.setProfissao("Advogada");

        exibirCliente(cliente2);

        System.out.println("\n========== RESUMO FINAL ==========");
        System.out.println("Total de Funcionarios: 2");
        System.out.println("Total de Clientes: 2");
        System.out.println("\nMaior salario: R$ " + String.format("%.2f", Math.max(func1.getSalario(), func2.getSalario())));
    }

    private static void exibirFuncionario(Funcionario funcionario) {
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Data de Nascimento: " + formatarData(funcionario.getDatanasc()));
        System.out.println("Endereco: " + funcionario.getEndereco());
        System.out.println("Telefones: " + formatarTelefones(funcionario));
        System.out.println("Matricula: " + funcionario.getMatricula());
        System.out.println("Salario: R$ " + String.format("%.2f", funcionario.getSalario()));
        System.out.println("Data de Admissao: " + formatarData(funcionario.getDataADM()));
        System.out.println("Cargo: " + funcionario.getCargo());
        System.out.println();
    }

    private static void exibirCliente(Cliente cliente) {
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Data de Nascimento: " + formatarData(cliente.getDatanasc()));
        System.out.println("Endereco: " + cliente.getEndereco());
        System.out.println("Telefones: " + formatarTelefones(cliente));
        System.out.println("Codigo: " + cliente.getCodigo());
        System.out.println("Profissao: " + cliente.getProfissao());
        System.out.println();
    }

    private static String formatarData(LocalDate data) {
        return data != null ? data.format(DATE_FORMATTER) : "Data nao informada";
    }

    private static String formatarTelefones(com.joaomonteiro.model.Pessoa pessoa) {
        if (pessoa.getTelefones().isEmpty()) {
            return "Nenhum telefone informado";
        }
        return pessoa.getTelefones()
                .stream()
                .map(Telefone::toString)
                .collect(Collectors.joining(" | "));
    }
}
