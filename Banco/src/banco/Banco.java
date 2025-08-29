package banco;

import java.util.Scanner;

public class Banco {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int num;
        String nome;

        // Criando a primeira conta
        System.out.print("Qual o número da conta? ");
        num = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Qual o nome do dono da conta? ");
        nome = scanner.nextLine();

        ContaCorrente c1 = new ContaCorrente(num, nome);
        
        Conta minhaConta = new Conta(num, nome);

        System.out.println("Nome do titular: " + minhaConta.nome);
        System.out.println("Saldo atual: " + minhaConta.getSaldo());

        minhaConta.deposita(1500);
        System.out.println("Saldo após depósito: " + minhaConta.getSaldo());

        if (minhaConta.saca(570)) {
            System.out.println("Consegui sacar, saldo: " + minhaConta.getSaldo());
        } else {
            System.out.println("Valor não disponível para saque, saldo: " + minhaConta.getSaldo());
        }

        if (minhaConta.saca(5000)) {
            System.out.println("Consegui sacar, saldo: " + minhaConta.getSaldo());
        } else {
            System.out.println("Valor não disponível para saque, saldo: " + minhaConta.getSaldo());
        }

        // Criando a segunda conta
        System.out.print("Qual o número da conta? ");
        num = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Qual o nome do correntista? ");
        nome = scanner.nextLine();

        Conta meuSonho = new Conta(num, nome);

        System.out.println("\nConta: " + minhaConta.numero + "\nCorrentista: " + minhaConta.nome + "\nSaldo: " + minhaConta.getSaldo());
        System.out.println("\nConta: " + meuSonho.numero + "\nCorrentista: " + meuSonho.nome + "\nSaldo: " + meuSonho.getSaldo());

        if (meuSonho.transfere(minhaConta, 500)) {
            System.out.println("\nTransferência realizada");
            System.out.println("Saldo da minha conta: " + minhaConta.getSaldo());
            System.out.println("Saldo dos meus sonhos: " + meuSonho.getSaldo());
        } else {
            System.out.println("Transferência não realizada !!!");
        }

        System.out.println("\nMinha Conta:");
        System.out.println("Conta: " + minhaConta.numero + "\nCorrentista: " + minhaConta.nome + "\nSaldo: " + minhaConta.getSaldo());

        System.out.println("\nMeu Sonho:");
        System.out.println("Conta: " + meuSonho.numero + "\nCorrentista: " + meuSonho.nome + "\nSaldo: " + meuSonho.getSaldo());

        scanner.close();
    }
}