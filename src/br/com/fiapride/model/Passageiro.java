package br.com.fiapride.model;

/**
 * Representa um passageiro cadastrado no aplicativo FiapRide.
 * Possui construtores para inicializacao segura de objetos.
 */
public class Passageiro {

    private String nome;
    private String cpf;
    private double saldo;
    private int nota;

    // ===== CONSTRUTORES =====

    /**
     * Construtor padrao - inicializa com valores default.
     */
    public Passageiro() {
        this("Sem nome", "000.000.000-00");
    }

    /**
     * Construtor customizado com nome e CPF.
     * @param nome nome do passageiro
     * @param cpf CPF no formato XXX.XXX.XXX-XX
     */
    public Passageiro(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = 0.0;
        this.nota = 5;
    }

    /**
     * Construtor completo.
     */
    public Passageiro(String nome, String cpf, double saldoInicial) {
        this(nome, cpf);
        if (saldoInicial > 0) {
            this.saldo = saldoInicial;
        }
    }

    // ===== GETTERS =====

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNota() {
        return nota;
    }

    // ===== SETTERS COM VALIDACAO =====

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: nome nao pode ser vazio.");
            return;
        }
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf.length() != 14) {
            System.out.println("Erro: CPF invalido. Formato esperado: XXX.XXX.XXX-XX");
            return;
        }
        this.cpf = cpf;
    }

    public void setNota(int nota) {
        if (nota < 1 || nota > 5) {
            System.out.println("Erro: nota deve ser entre 1 e 5.");
            return;
        }
        this.nota = nota;
    }

    // ===== METODOS DE NEGOCIO =====

    public void adicionarSaldo(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: valor deve ser positivo.");
            return;
        }
        this.saldo += valor;
        System.out.println("Saldo atualizado: R$" + this.saldo);
    }

    public boolean pagar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: valor da viagem invalido.");
            return false;
        }
        if (this.saldo < valor) {
            System.out.println("Saldo insuficiente. Saldo atual: R$" + this.saldo);
            return false;
        }
        this.saldo -= valor;
        System.out.println("Pagamento de R$" + valor + " realizado. Saldo restante: R$" + this.saldo);
        return true;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | CPF: " + cpf
                + " | Saldo: R$" + saldo + " | Nota: " + nota);
    }
}
