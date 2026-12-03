
public class CuentaCorriente extends Cuenta {

    private final long COMISION = 2000;
    private final long LIMITE_SOBREGIRO = -500000;

    public CuentaCorriente(String numero, String titular, long saldo) {
        super(numero, titular, saldo);
    }

    @Override
    public String retirar(long monto) {

        if (monto <= 0) {
            return "monto inválido";
        }

        long nuevoSaldo = saldo - monto - COMISION;

        if (nuevoSaldo < LIMITE_SOBREGIRO) {
            return "supera el cupo de sobregiro";
        }

        saldo = nuevoSaldo;

        return null;
    }
}

