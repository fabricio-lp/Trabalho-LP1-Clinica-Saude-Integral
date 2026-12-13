import java.util.Scanner;
import classes.Clinica;

/*GRUPO D - Sistema de Clínica Médica
Descrição: Sistema destinado ao gerenciamento de uma clínica médica, permitindo controlar pacientes, profissionais, consultas e especialidades.
O sistema deverá permitir:
Classes:
Relacionamentos:
Regras de negócio (Implementar):
* Não permitir agendamento de consulta para paciente inexistente;
* Um profissional não poderá possuir duas consultas no mesmo horário;
* Uma consulta deverá estar associada a um paciente e a um profissional;
* O profissional deverá possuir uma especialidade cadastrada;
* Não permitir o cancelamento de uma consulta que já tenha sido realizada;
* Ao concluir uma consulta, ela deverá ser marcada como realizada.

javac -d bin src/classes/*.java src/Main.java
java -cp bin Main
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
                case 1:
                    { 
                    System.out.println("\n--- Cadastro de Especialidade ---");
                    System.out.print("Nome da especialidade: ");
                    String nome = scanner.nextLine();
                    System.out.print("Descricao: ");
                    String descricao = scanner.nextLine();
                    clinica.cadastrarEspecialidade(nome, descricao);
                    voltarMenu();
                    break;
                }

                case 2:
                    {
                    System.out.println("\n--- Cadastro de Profissional ---");
                    System.out.println("[1]  Médico");
                    System.out.println("[2]  Fisioterapeuta");
                    System.out.println("[3]  Dentista");
                    System.out.print("Escolha: ");
                    int tipo = lerInteiro(scanner);
                    if (tipo == 1)
                        System.out.print("CRM: ");
                    else if (tipo == 2) 
                        System.out.print("CREFITO: ");
                    else if (tipo == 3) 
                        System.out.print("CRO: ");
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
                    voltarMenu();
                    break;
                }

                case 3:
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
                    voltarMenu();
                    break;
                }
                case 4:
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
                    if (tipo == 1)
                        System.out.print("CRM: ");
                    else if (tipo == 2) 
                        System.out.print("CREFITO: ");
                    else if (tipo == 3) 
                        System.out.print("CRO: ");
                    String registro = scanner.nextLine();
                    System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
                    String dataHora = scanner.nextLine();
                    clinica.agendarConsulta(cpfConsulta, tipo, registro, dataHora);
                    voltarMenu();
                    break;
                }
                case 5:
                    {
                    System.out.println("\n--- Concluir Consulta ---");
                    clinica.listarConsultasAgendadas();
                    System.out.print("Codigo da consulta: ");
                    int codigo = lerInteiro(scanner);
                    System.out.print("Observacao medica: ");
                    String obs = scanner.nextLine();
                    clinica.concluirConsulta(codigo, obs);
                    voltarMenu();
                    break;
                }
                case 6:
                    {
                    System.out.println("\n--- Cancelar Consulta ---");
                    clinica.listarConsultasAgendadas();
                    System.out.print("Codigo da consulta: ");
                    int codigoCancelamento = lerInteiro(scanner);
                    clinica.cancelarConsulta(codigoCancelamento);
                    voltarMenu();
                    break;
                }
                case 7:
                    clinica.listarEspecialidades();
                    voltarMenu();
                    break;

                case 8:
                    clinica.listarProfissionais();
                    voltarMenu();
                    break;

                case 9:
                    clinica.listarPacientes();
                    voltarMenu();
                    break;

                case 10:
                    {
                    System.out.println("\n--- Consultas por Paciente ---");
                    System.out.print("CPF do paciente: ");
                    String cpfPaciente = scanner.nextLine();
                    clinica.listarConsultasPorPaciente(cpfPaciente);
                    voltarMenu();
                    break;
                }
                case 11:
                    {
                    System.out.println("\n--- Consultas por Profissional ---");
                    System.out.println("[1]  Médico");
                    System.out.println("[2]  Fisioterapeuta");
                    System.out.println("[3]  Dentista");
                    System.out.print("Escolha: ");
                    int tipo = lerInteiro(scanner);
                    if (tipo == 1)
                        System.out.print("CRM: ");
                    else if (tipo == 2) 
                        System.out.print("CREFITO: ");
                    else if (tipo == 3) 
                        System.out.print("CRO: ");
                    String registro = scanner.nextLine();
                    clinica.listarConsultasPorProfissional(tipo, registro);
                    voltarMenu();
                    break;
                }
                case 12:
                    clinica.listarConsultasAgendadas();
                    voltarMenu();
                    break;

                case 13:
                    clinica.listarTodasConsultas();
                    voltarMenu();
                    break;

                case 14:
                    clinica.exibirRelatorio();
                    voltarMenu();
                    break;
                
                case 15:
                    clinica.listarAtendimentos();
                    voltarMenu();
                    break;

                case 0:
                    System.out.println("\nEncerrando o sistema. Ate logo!");
                    break;

                default:
                    System.out.println("\nOpcao invalida. Tente novamente.");
                    voltarMenu();
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
    public static void voltarMenu() {
        IO.println("\nPressione ENTER para voltar ao menu.");
        IO.readln();
    }

    private static int lerInteiro(Scanner scanner) {
    while (true) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.print("Digite um número válido: ");
        }
    }
}

}
