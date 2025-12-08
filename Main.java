import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Ecomp empresa = new Ecomp();
        int opcao;

        do {
            System.out.println("\n---------- MENU ----------");
            System.out.println("1 - Cadastrar Membro");
            System.out.println("2 - Cadastrar Projeto");
            System.out.println("3 - Cadastrar Desenvolvedor em Projeto");
            System.out.println("4 - Cadastrar Atividade");
            System.out.println("5 - Cadastrar Item Fiscal");   
            System.out.println("6 - Gerar Relatório");
            System.out.println("7 - Sair");
            System.out.println("--------------------------");
            System.out.print("Escolha uma opção: ");
            opcao = in.nextInt();
            in.nextLine(); // consumir quebra de linha

            switch (opcao) {

                case 1: // cadastrar membro
                    System.out.print("Nome: ");
                    String nome = in.nextLine();

                    System.out.print("CPF: ");
                    String cpf = in.nextLine();

                    System.out.print("Email: ");
                    String email = in.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = in.nextLine();

                    empresa.cadastrarMembro(nome, cpf, email, cargo);
                    System.out.println("Membro cadastrado!");
                break;

                case 2: // cadastrar projeto
                    System.out.print("Data de início: ");
                    String dataInicio = in.nextLine();

                    System.out.print("Prazo: ");
                    String prazo = in.nextLine();

                    System.out.print("Descrição: ");
                    String desc = in.nextLine();

                    System.out.print("Contrato: ");
                    String contrato = in.nextLine();

                    empresa.cadastrarProjeto(dataInicio, prazo, desc, contrato, in);
                    System.out.println("Projeto cadastrado!");
                break;

                case 3: // cadastrar dev em projeto
                    System.out.print("CPF do membro: ");
                    String cpfDev = in.nextLine();

                    System.out.print("Número do projeto: ");
                    int numProj = in.nextInt();
                    in.nextLine();

                    empresa.cadastrarDesenvolvedor(cpfDev, numProj);
                    System.out.println("Desenvolvedor vinculado ao projeto!");
                break;

                case 4: // cadastrar atividade
                    System.out.print("Nome da atividade: ");
                    String nomeAtiv = in.nextLine();

                    System.out.print("Duração (minutos): ");
                    int dur = in.nextInt();
                    in.nextLine();

                    System.out.print("Local: ");
                    String local = in.nextLine();

                    System.out.print("Objetivo: ");
                    String objetivo = in.nextLine();

                    System.out.print("Resumo: ");
                    String resumo = in.nextLine();

                    System.out.print("Quantos participantes? ");
                    int qtd = in.nextInt();
                    in.nextLine();

                    String[] cpfs = new String[qtd];

                    for (int i = 0; i < qtd; i++) {
                        System.out.print("CPF do participante " + (i + 1) + ": ");
                        cpfs[i] = in.nextLine();
                    }

                    empresa.cadastrarAtividade(
                        nomeAtiv, dur, local, cpfs, objetivo, resumo
                    );

                    System.out.println("Atividade cadastrada!");
                break;
                case 5: 
                    System.out.print("Data do item fiscal: ");
                    String dataIF = in.nextLine();

                    System.out.print("Valor: ");
                    float valor = in.nextFloat();
                    in.nextLine();

                    System.out.print("Tipo do gasto: ");
                    String tipoIF = in.nextLine();

                    empresa.cadastrarItemFiscal(dataIF, valor, tipoIF);
                    System.out.println("Item Fiscal cadastrado!");
                break;

                case 6: // gerar relatório
                    System.out.print("Tipo de relatório (atividade / prestconta): ");
                    String tipo = in.nextLine();

                    empresa.gerarRelatorio(tipo);
                break;

                case 7:
                    System.out.println("Saindo...");
                break;

                default:
                    System.out.println("Opção inválida!");
                break;
            }

        } while (opcao != 7);

        in.close();
    }
}
