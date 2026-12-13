import java.util.Scanner;
import classes.Clinica;

/*GRUPO D - Sistema de Clínica Médica
Refatorar a funcionalidade de gerenciamento ou consulta do histórico de atendimentos.
Utilizar classes Wrapper para representar informações numéricas das consultas.
Implementar uma classe interna relacionada à organização de informações de atendimento.
Utilizar o Debug para investigar um problema relacionado ao agendamento ou ao histórico.
Refatorar pelo menos três trechos do sistema, melhorando sua organização.
•
•
Funcionamento do sistema;
Utilização de classes internas;
Utilização de Boxing, Unboxing e Classes Wrapper;
Investigação e correção de um problema utilizando Debug;
Pelo menos três melhorias realizadas no código;
Diagrama de Classes UML atualizado.

Fabrício Lisboa Prado, Ivo Carlos Moreira Lima,
João Vítor Carvalho Souza, Rhuan Rocha Rodrigues.
*/ 

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Clinica clinica = new Clinica("Clinica Saude Integral");
        clinica.carregarDadosTeste();
        int opcao = -1;

        System.out.println("===================================================");
        System.out.println("   BEM-VINDO AO SISTEMA DA CLINICA SAUDE INTEGRAL  ");
        System.out.println("===================================================");

        do {
            System.out.println("\n===================================================");
            System.out.println("                  MENU PRINCIPAL");
            System.out.println("===================================================");
            System.out.println("  [1]  Cadastrar Especialidade");
            System.out.println("  [2]  Cadastrar Profissional");
            System.out.println("  [3]  Cadastrar Paciente");
            System.out.println("  [4]  Agendar Consulta");
            System.out.println("  [5]  Concluir Consulta");
            System.out.println("  [6]  Cancelar Consulta");
            System.out.println("  [7]  Listar Especialidades");
            System.out.println("  [8]  Listar Profissionais");
            System.out.println("  [9]  Listar Pacientes");
            System.out.println("  [10] Consultas por Paciente");
            System.out.println("  [11] Consultas por Profissional");
            System.out.println("  [12] Listar Consultas Agendadas");
            System.out.println("  [13] Listar Todas as Consultas");
            System.out.println("  [14] Relatorio Geral");
            System.out.println("  [15] Demonstrar Atendimentos");
            System.out.println("  [0]  Sair");
            System.out.println("===================================================");

            System.out.print("Escolha uma opcao: ");
            opcao = lerInteiro(scanner);

            switch (opcao) {
                case 1: // Cadastrar Especialidade
                    { 
                    System.out.println("\n--- Cadastro de Especialidade ---");
                    System.out.print("Nome da especialidade: ");
                    String nome = scanner.nextLine();
                    System.out.print("Descricao: ");
                    String descricao = scanner.nextLine();
                    clinica.cadastrarEspecialidade(nome, descricao);
                    voltarMenu(scanner);
                    break;
                }

                case 2: // Cadastrar Profissional
                    {
                    System.out.println("\n--- Cadastro de Profissional ---");
                    System.out.println("[1]  Médico");
                    System.out.println("[2]  Fisioterapeuta");
                    System.out.println("[3]  Dentista");
                    System.out.print("Escolha: ");
                    int tipo = lerInteiro(scanner);
                    escolherTipo(tipo);
                    String registro = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nomeProf = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("\n--- Lista de Especialidades ---");
                    clinica.listarEspecialidades();
                    System.out.print("Codigo da especialidade: ");
                    int codEsp = lerInteiro(scanner);
                    clinica.cadastrarProfissional(tipo, registro, nomeProf, telefone, codEsp);
                    voltarMenu(scanner);
                    break;
                }

                case 3: // Cadastrar Paciente
                    {
                    System.out.println("\n--- Cadastro de Paciente ---");
                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nomePaciente = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefonePaciente = scanner.nextLine();
                    System.out.print("Data de nascimento (dd/MM/yyyy): ");
                    String dataNasc = scanner.nextLine();
                    clinica.cadastrarPaciente(cpf, nomePaciente, telefonePaciente, dataNasc);
                    voltarMenu(scanner);
                    break;
                }
                case 4: // Agendar Consulta
                    {
                    System.out.println("\n--- Agendamento de Consulta ---");
                    clinica.listarPacientes();
                    System.out.print("CPF do paciente: ");
                    String cpfConsulta = scanner.nextLine();
                    System.out.println("\n--- Lista de Profissionais ---");
                    clinica.listarProfissionais();
                    System.out.println("[1]  Médico");
                    System.out.println("[2]  Fisioterapeuta");
                    System.out.println("[3]  Dentista");
                    System.out.print("Escolha: ");
                    int tipo = lerInteiro(scanner);
                    escolherTipo(tipo);
                    String registro = scanner.nextLine();
                    System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
                    String dataHora = scanner.nextLine();
                    clinica.agendarConsulta(cpfConsulta, tipo, registro, dataHora);
                    voltarMenu(scanner);
                    break;
                }
                case 5: // Concluir Consulta
                    {
                    System.out.println("\n--- Concluir Consulta ---");
                    clinica.listarConsultasAgendadas();
                    System.out.print("Codigo da consulta: ");
                    int codigo = lerInteiro(scanner);
                    System.out.print("Observacao medica: ");
                    String obs = scanner.nextLine();
                    clinica.concluirConsulta(codigo, obs);
                    voltarMenu(scanner);
                    break;
                }
                case 6: // Cancelar Consulta
                    {
                    System.out.println("\n--- Cancelar Consulta ---");
                    clinica.listarConsultasAgendadas();
                    System.out.print("Codigo da consulta: ");
                    int codigoCancelamento = lerInteiro(scanner);
                    clinica.cancelarConsulta(codigoCancelamento);
                    voltarMenu(scanner);
                    break;
                }
                case 7: // Listar Especialidades
                    clinica.listarEspecialidades();
                    voltarMenu(scanner);
                    break;

                case 8: // Listar Profissionais
                    clinica.listarProfissionais();
                    voltarMenu(scanner);
                    break;

                case 9: // Listar Pacientes
                    clinica.listarPacientes();
                    voltarMenu(scanner);
                    break;

                case 10: // Consultas por Paciente
                    {
                    System.out.println("\n--- Consultas por Paciente ---");
                    System.out.print("CPF do paciente: ");
                    String cpfPaciente = scanner.nextLine();
                    clinica.listarConsultasPorPaciente(cpfPaciente);
                    voltarMenu(scanner);
                    break;
                }
                case 11: // Consultas por Profissional
                    {
                    System.out.println("\n--- Consultas por Profissional ---");
                    System.out.println("[1]  Médico");
                    System.out.println("[2]  Fisioterapeuta");
                    System.out.println("[3]  Dentista");
                    System.out.print("Escolha: ");
                    int tipo = lerInteiro(scanner);
                    escolherTipo(tipo);
                    String registro = scanner.nextLine();
                    clinica.listarConsultasPorProfissional(tipo, registro);
                    voltarMenu(scanner);
                    break;
                }
                case 12: // Listar Consultas Agendadas
                    clinica.listarConsultasAgendadas();
                    voltarMenu(scanner);
                    break;

                case 13: // Listar Todas as Consultas
                    clinica.listarTodasConsultas();
                    voltarMenu(scanner);
                    break;

                case 14: // Relatorio Geral
                    clinica.exibirRelatorio();
                    voltarMenu(scanner);
                    break;
                
                case 15: // Demonstrar Atendimentos
                    clinica.listarAtendimentos();
                    voltarMenu(scanner);
                    break;

                case 0: // Sair
                    System.out.println("\nEncerrando o sistema. Ate logo!");
                    break;

                default: // Opcao Invalida
                    System.out.println("\nOpcao invalida. Tente novamente.");
                    voltarMenu(scanner);
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
    public static void voltarMenu(Scanner scanner) {
        System.out.println("\nPressione ENTER para voltar ao menu.");
        scanner.nextLine();
    }

    private static int lerInteiro(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Digite um número válido: ");
        }

        int numero = scanner.nextInt();
        scanner.nextLine();
        return numero;
    }

    public static void escolherTipo(int tipo) {
        if (tipo == 1)
            System.out.print("CRM: ");
        else if (tipo == 2) 
            System.out.print("CREFITO: ");
        else if (tipo == 3) 
            System.out.print("CRO: ");
    }

}
