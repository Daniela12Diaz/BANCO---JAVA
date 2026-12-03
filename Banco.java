
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.Comparator;

public class Banco {

    private Map<String, Cuenta> cuentas;
    private List<String> rechazadas;

    public Banco() {
        cuentas = new HashMap<>();
        rechazadas = new ArrayList<>();
    }

    public void procesar(String linea, int numeroLinea) {

        String[] datos = linea.trim().split("\\s+");

        try {

            if (datos.length == 0 || datos[0].isEmpty()) {
                return;
            }

            String operacion = datos[0];

            switch (operacion) {

                case "CREAR":

                    if (datos.length < 5) {
                        rechazar(numeroLinea, linea, "datos incompletos");
                        break;
                    }

                    String tipo = datos[1];
                    String numero = datos[2];

                    String titular = "";

                    for (int i = 3; i < datos.length - 1; i++) {
                        titular += datos[i] + " ";
                    }

                    titular = titular.trim();

                    long saldoInicial =
                        Long.parseLong(datos[datos.length - 1]);

                    if (saldoInicial < 0) {
                        rechazar(numeroLinea, linea, "saldo inicial inválido");
                        break;
                    }

                    if (cuentas.containsKey(numero)) {
                        rechazar(numeroLinea, linea, "la cuenta ya existe");
                        break;
                    }

                    if (tipo.equals("AHORROS")) {
                        cuentas.put(numero,
                            new CuentaAhorros(numero, titular, saldoInicial));

                    } else if (tipo.equals("CORRIENTE")) {
                        cuentas.put(numero,
                            new CuentaCorriente(numero, titular, saldoInicial));

                    } else {
                        rechazar(numeroLinea, linea, "tipo de cuenta desconocido");
                    }

                    break;

                case "DEPOSITAR":

                    if (datos.length != 3) {
                        rechazar(numeroLinea, linea, "datos incompletos");
                        break;
                    }

                    long deposito = Long.parseLong(datos[2]);

                    if (deposito <= 0) {
                        rechazar(numeroLinea, linea, "monto inválido");
                        break;
                    }

                    Cuenta cuentaDeposito = cuentas.get(datos[1]);

                    if (cuentaDeposito == null) {
                        rechazar(numeroLinea, linea, "la cuenta no existe");
                        break;
                    }

                    cuentaDeposito.depositar(deposito);

                    break;

                case "RETIRAR":

                    if (datos.length != 3) {
                        rechazar(numeroLinea, linea, "datos incompletos");
                        break;
                    }

                    long retiro = Long.parseLong(datos[2]);

                    if (retiro <= 0) {
                        rechazar(numeroLinea, linea, "monto inválido");
                        break;
                    }

                    Cuenta cuentaRetiro = cuentas.get(datos[1]);

                    if (cuentaRetiro == null) {
                        rechazar(numeroLinea, linea, "la cuenta no existe");
                        break;
                    }

                    String errorRetiro = cuentaRetiro.retirar(retiro);

                    if (errorRetiro != null) {
                        rechazar(numeroLinea, linea, errorRetiro);
                    }

                    break;

                case "TRANSFERIR":

                    if (datos.length != 4) {
                        rechazar(numeroLinea, linea, "datos incompletos");
                        break;
                    }

                    long transferencia = Long.parseLong(datos[3]);

                    if (transferencia <= 0) {
                        rechazar(numeroLinea, linea, "monto inválido");
                        break;
                    }

                    Cuenta origen = cuentas.get(datos[1]);
                    Cuenta destino = cuentas.get(datos[2]);

                    if (origen == null || destino == null) {
                        rechazar(numeroLinea, linea, "la cuenta no existe");
                        break;
                    }

                    String errorTransferencia =
                        origen.retirar(transferencia);

                    if (errorTransferencia != null) {
                        rechazar(numeroLinea, linea, errorTransferencia);
                        break;
                    }

                    destino.depositar(transferencia);

                    break;

                default:

                    rechazar(numeroLinea, linea, "operación desconocida");

                    break;
            }

        } catch (NumberFormatException e) {

            rechazar(numeroLinea, linea, "monto inválido");
        }
    }

    private void rechazar(int numeroLinea, String operacion, String motivo) {

        rechazadas.add(
            "Línea " + numeroLinea + ": " +
            operacion + " -> " + motivo
        );
    }

    public void mostrarReporte() {

        List<Cuenta> lista = new ArrayList<>(cuentas.values());

        Collections.sort(lista, new Comparator<Cuenta>() {
            @Override
            public int compare(Cuenta a, Cuenta b) {
                return Long.compare(b.getSaldo(), a.getSaldo());
            }
        });

        System.out.println("\nSALDOS");

        for (Cuenta cuenta : lista) {

            System.out.println(
                cuenta.getNumero() + " " +
                cuenta.getTitular() + " " +
                cuenta.getSaldo()
            );
        }

        System.out.println("\nRECHAZADAS (" + rechazadas.size() + ")");

        for (String error : rechazadas) {
            System.out.println(error);
        }
    }
}


