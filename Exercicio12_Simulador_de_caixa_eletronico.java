package Exercicios_de_Logica;

/* Desenvolver um programa que simule as operações básicas
 * de um caixa eletrônico, permitindo consultar saldo,
 * realizar depósitos e saques, validar transações e
 * apresentar um relatório final das operações realizadas.
 */

import java.util.Scanner;
import java.util.Locale;

public class Exercicio12_Simulador_de_caixa_eletronico {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double saldo = 1000.00;
        double valorDeposito;
        double valorSaque;
        int escolha;
        int quantidadeDepositos = 0;
        int quantidadeSaques = 0;


        do {
            System.out.println("===== CAIXA ELETRÔNICO =====");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Realizar depósito");
            System.out.println("3 - Realizar saque");
            System.out.println("4 - Encerrar");

            escolha = sc.nextInt();

            while (escolha > 4 || escolha < 1) {
                System.out.print("Digite o número correto: ");
                escolha = sc.nextInt();
            }

            switch (escolha) {

                case 1:
                    System.out.printf("Saldo = R$ %.2f%n", saldo);
                    break;

                case 2:
                    System.out.print("Digite o valor que deseja depositar: ");
                    valorDeposito = sc.nextDouble();

                    while(valorDeposito <= 0) {
                        System.out.print("Digite o valor correto: ");
                        valorDeposito = sc.nextDouble();
                    }

                    saldo += valorDeposito;
                    System.out.printf("Saldo total: R$ %.2f%n", saldo);
                    quantidadeDepositos++;
                    break;

                case 3:
                    System.out.print("Digite o valor que deseja sacar: ");
                    valorSaque = sc.nextDouble();

                    while(valorSaque <= 0 || valorSaque > saldo) {
                        System.out.print("Valor inválido ou saldo insuficiente. Digite novamente: ");
                        valorSaque = sc.nextDouble();
                    }

                    saldo -= valorSaque;
                    System.out.printf("Saldo total: R$ %.2f%n", saldo);
                    quantidadeSaques++;
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;
            }
        } while (escolha != 4);

        System.out.println("\n===== Relatório do Caixa Eletrônico =====");
        System.out.println("Depósitos realizados: " + quantidadeDepositos);
        System.out.println("Saques Realizados: " + quantidadeSaques);
        System.out.printf("Saldo Final: R$ %.2f%n", saldo);

        sc.close();
    }
}
