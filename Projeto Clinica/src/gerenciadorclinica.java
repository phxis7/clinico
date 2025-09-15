public class gerenciadorclinica import java.util.Scanner;

public class GerenciadorClinica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();
        boolean sair = false;

        while (!sair) {
            System.out.println("\n===============================");
            System.out.println("1. Adicionar novo paciente à fila");
            System.out.println("2. Atender próximo paciente");
            System.out.println("3. Exibir fila de atendimento");
            System.out.println("4. Exibir histórico de atendimentos");
            System.out.println("5. Sair");
            System.out.println("===============================");

            System.out.print("Escolha uma opção: ");
            if (!sc.hasNextInt()) {
                System.out.println("Entrada inválida! Digite um número entre 1 e 5.");
                sc.next();
                continue;
            }
            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome do paciente: ");
                String nome = sc.nextLine();

                int idade;
                while (true) {
                    System.out.print("Idade do paciente: ");
                    if (sc.hasNextInt()) {
                        idade = sc.nextInt();
                        sc.nextLine();
                        break;
                    } else {
                        System.out.println("Idade inválida! Digite um número inteiro.");
                        sc.next();
                    }
                }

                System.out.print("Sintoma do paciente: ");
                String sintoma = sc.nextLine();

                Paciente p = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(p);

            } else if (opcao == 2) {
                Paciente atendido = fila.atenderPaciente();
                if (atendido != null) {
                    System.out.println("Atendendo paciente:");
                    System.out.println(atendido.exibirInfo());
                    historico.adicionarAoHistorico(atendido);
                }

            } else if (opcao == 3) {
                fila.mostrarFila();

            } else if (opcao == 4) {
                historico.mostrarHistorico();

            } else if (opcao == 5) {
                System.out.println("Saindo...");
                sair = true;

            } else {
                System.out.println("Opção inválida! Digite um número entre 1 e 5.");
            }
        }

        sc.close();
    }
}
{
}
