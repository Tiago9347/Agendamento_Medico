package Agendamento_Medico;

import Agendamento_Medico.Entities.Horarios;
import Agendamento_Medico.Entities.Paciente;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Horarios sistemaHorarios = new Horarios();

        System.out.println("=== SISTEMA DE AGENDAMENTO MEDICO ===");
        System.out.print("Informe o seu CPF: ");
        String cpfDigitado = sc.nextLine();
        System.out.print("Informe o seu Nome: ");
        String nomeDigitado = sc.nextLine();
        sistemaHorarios.exibirMenuEspecialidades();
        System.out.print("\nDigite o nome da especialidade desejada (ex: Dentista): ");
        String espDigitada = sc.nextLine();
        System.out.print("Possui cadastro ativo ou deseja ativar agora? (S/N): ");
        String confirmarCadastro = sc.nextLine().trim().toUpperCase();

        if (confirmarCadastro.equals("S")) {
            Paciente pacienteAtivo = new Paciente(cpfDigitado, nomeDigitado);
            System.out.println("\nPaciente de indice numero " + pacienteAtivo.getPacienteAtual() + " carregado.");
            System.out.println("Bem-vindo(a), " + pacienteAtivo.getNome() + "!");
            boolean temEspecialidade = sistemaHorarios.listarHorarios(espDigitada);

            if (temEspecialidade) {
                System.out.print("\nEscolha o numero da opcao de horario desejada: ");
                int escolha = sc.nextInt();
                if (sistemaHorarios.agendar(escolha)) {
                    System.out.println("\nAgendamento confirmado!");
                    System.out.println("Consulta agendada com sucesso para " + pacienteAtivo.getNome() + ".");
                } else {
                    System.out.println("\nHorario indisponivel ou invalido.");
                }
            } else {
                System.out.println("Nao ha horarios disponiveis para a especialidade: " + espDigitada);
            }

        } else {
            System.out.println("\nPaciente nao cadastrado.");
            System.out.println("Encerrando o processo de agendamento.");
        }

    }
}