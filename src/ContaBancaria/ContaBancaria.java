package ContaBancaria;

public class ContaBancaria {
    private int numeroConta;
    private String nomeTitular;
    private double saldo = 0.0;

    public void setNumeroConta(int numeroConta){
        this.numeroConta = numeroConta;
    }
    public void setNomeTitular(String nomeTitular){
        this.nomeTitular = nomeTitular;
    }
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public int getNumeroConta(){
        return numeroConta;
    }
    public String getNomeTitular(){
        return nomeTitular;
    }
    public double getSaldo(){
        return saldo;
    }
    public void deposit(double value){
        this.saldo += value;
    }
    public void withdraw(double value){
        this.saldo -= value+5;
    }

    public String conta(){
        return String.format("Account %d," +
                " Holder: %s, balance: $%.2f.%n",getNumeroConta(),getNomeTitular(),getSaldo());
    }



}
