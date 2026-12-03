
public abstract class Cuenta {

    private String numero;
    private String titular;
    protected long saldo;

    public Cuenta(String numero, String titular, long saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public long getSaldo() {
        return saldo;
    }

    public boolean depositar(long monto) {
        if (monto <= 0) {
            return false;
        }

        saldo = saldo + monto;
        return true;
    }

    // Cada tipo de cuenta tendrá su propia regla de retiro.
    public abstract String retirar(long monto);
}
