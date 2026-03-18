import java.util.Scanner;

/* Projeto Básico de Registro e navegação de conta bancaria*/
public class Main {
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        double saldo = 2800.00;
        int operacoesDisponiveis = 0;
        double valorRecebido = 0;
        double valorEnviado = 0;
        System.out.println("DADOS INICIAIS DO CLIENTE:");
        System.out.println("Nome: Paulo Henrique");
        System.out.println("Tipo de conta: Corrente");
        System.out.println("Saldo Inicial: " + saldo);
        while (true) {
            System.out.println("Operações disponiveis");
            System.out.println("1- Consultar saldo da conta");
            System.out.println("2- Receber valores");
            System.out.println("3- Transferência de valores");
            System.out.println("4- Sair");

            System.out.println("Qual opção deseja selecionar: ");
            operacoesDisponiveis = entradaDeDados.nextInt();

            if (operacoesDisponiveis == 1) {
                System.out.println("O saldo da conta é " + saldo);
            } else if (operacoesDisponiveis == 2) {
                System.out.println("Digite o valor que vai ser recebido: ");
                valorRecebido = entradaDeDados.nextDouble();
                if (valorRecebido <= 0) {
                    System.out.println("Valor inválido");
                }else {

                    saldo = saldo + valorRecebido;

                    System.out.println("Você recebeu " + valorRecebido);
                    System.out.println("O saldo agora é " + saldo);
                }

            } else if (operacoesDisponiveis == 3) {
                System.out.println("Digite o valor que deseja Transferir:  ");
                valorEnviado = entradaDeDados.nextDouble();

                if (valorEnviado <= 0) {
                    System.out.println("Valor inválido");
                }
                    else if (saldo < valorEnviado ) {
                    System.out.println("Você não tem saldo o suficiente");

                } else {
                    saldo = saldo - valorEnviado;

                    System.out.println("O valor de " + valorEnviado + " foi transferido");
                    System.out.println("O saldo em conta agora é " + saldo);
                }

            } else if (operacoesDisponiveis == 4) {
                System.out.println("Saindo...");
                break;

            } else {
                System.out.println("número digitado invalido");
            }

        }
    }
}