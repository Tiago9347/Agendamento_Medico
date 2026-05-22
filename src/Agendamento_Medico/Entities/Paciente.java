package Agendamento_Medico.Entities;

public class Paciente {
    private String cpf;
    private String nome;
    private int pacienteAtual;

    public Paciente(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
        this.pacienteAtual = 1;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public int getPacienteAtual() {
        return this.pacienteAtual;
    }
}