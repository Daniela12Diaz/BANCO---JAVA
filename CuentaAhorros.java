
public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(String numero, String titular, long saldo) {
        super(numero, titular, saldo);
    }

    @Override
    public String retirar(long monto) {

        if (monto <= 0) {
            return "monto inválido";
        }

        if (monto > saldo) {
            return "saldo insuficiente";
        }

        saldo = saldo - monto;

        return null;
    }
}

