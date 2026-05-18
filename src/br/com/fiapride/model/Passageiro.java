package br.com.fiapride.model;

/**
 * Representa um passageiro cadastrado no aplicativo FiapRide.
 * Atributos encapsulados com validacao nos setters.
 */
public class Passageiro {

    private String nome;
    private String cpf;
    private double saldo;
    private int nota;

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

    // Saldo nao tem setter publico - so pode ser alterado via metodos de negocio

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
