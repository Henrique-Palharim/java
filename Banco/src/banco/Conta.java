package banco;

public class Conta {
    
    public int numero;
    public String nome;
    private double saldo;
    private double limite;
    
    public final double TAXA_JUROS = 0.03; // criando uma constante em java (final)
    public static double cashBack = 0.01;
    
    // Construtor com parâmetros
    public Conta(int num, String nome) {
        this.saldo = 0;
        this.limite = 200.00;
        this.numero = num;
        this.nome = nome;
    }
    
    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    void deposita(double valor) {
        this.saldo += valor;
    }

    boolean saca(double valor) {
        if (this.saldo < valor) {
            return false;
        } else {
            this.saldo -= valor;
            return true;
        }
    }

    boolean transfere(Conta destino, double valor) {
        if (this.saca(valor)) {
            destino.deposita(valor);
            return true;
        } else {
            return false;
        }
    }
}