import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        float saldo = 2000;
        String nome = "Alezinho";
        String tipoconta = "Corrente";

        System.out.println("#####################\nDados do cliente: \n"+nome+"\nTipo de conta: \n"+tipoconta+"\nSaldo: "+saldo+"\n#####################\n");
        String menu = "\nOperações:\n\n1- Consultar saldo\n2- Depósito\n3- Saque\n4- Sair";

        int opcao = 0;

        while (opcao!=4){
            System.out.println(menu);
            opcao = sc.nextInt();
                switch (opcao){
                    case 1:
                        System.out.println("O saldo disponível na conta é de R$ "+saldo);
                        break;
                    case 2:
                        System.out.println("Qual valor você deseja depositar?");
                        float valordeposito = sc.nextFloat();
                        if (valordeposito>0){
                            saldo = saldo+valordeposito;
                            System.out.println("Depósito feito com sucesso!\n Saldo atualizado: "+saldo);

                        } else {
                            System.out.println("Valor inválido!");
                        }
                        break;
                    case 3:

                        System.out.println("Qual valor você deseja sacar?");
                        float valorsaque = sc.nextFloat();
                        if (valorsaque>saldo){
                            System.out.println("Não é possível efetuar esse saque!\nSaldo atual: " +saldo);
                        } else {
                            saldo = saldo - valorsaque;
                            System.out.println("Saque concluído! Saldo atualizado: "+saldo);
                        }
                        break;
                    case 4:
                        System.out.println("Consulta finalizada!");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            }
        }
    }