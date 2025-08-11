package Banco;

import ContaBancaria.ContaBancaria;

import java.util.Locale;
import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        ContaBancaria conta = new ContaBancaria();
        String continuar = "N";

        System.out.print("Enter account number: ");
        int numero = sc.nextInt();
        conta.setNumeroConta(numero);
        sc.nextLine();

        System.out.print("Enter account holder: ");
        String nome = sc.nextLine();
        conta.setNomeTitular(nome);

        System.out.print("Is there in initial deposit [S/N]: ");
        continuar= sc.nextLine();

        if (continuar.equalsIgnoreCase("S")){
            System.out.print("\nEnter initial deposit value: ");
            double saldo = sc.nextDouble();
            conta.setSaldo(saldo);
        }
        System.out.print("\nAccount data:");
        System.out.print(conta.conta());

        System.out.print("Enter a deposit value: ");
        double value =sc.nextDouble();
        conta.deposit(value);

        System.out.print("\nUpdate account data:\n");
        System.out.print(conta.conta());

        System.out.print("\nEnter a withdraw value: ");
        value =sc.nextDouble();
        conta.withdraw(value);

        System.out.print("Update account data:\n");
        System.out.print(conta.conta());

        sc.close();

    }
}
