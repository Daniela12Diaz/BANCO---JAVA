
public class Main {

    public static void main(String[] args) {

        Banco banco = new Banco();

        String[] operaciones = {

            "CREAR AHORROS A1 Ana 100000",
            "CREAR CORRIENTE C1 Luis 50000",
            "DEPOSITAR A1 50000",
            "RETIRAR A1 200000",
            "TRANSFERIR C1 A1 300000",
            "RETIRAR C1 100000",
            "RETIRAR C1 200000",
            "DEPOSITAR X9 10000",
            "DEPOSITAR A1 -5000"

        };

        // Ejecutar las operaciones en orden

        for (int i = 0; i < operaciones.length; i++) {

            banco.procesar(operaciones[i], i + 1);

        }

        // Mostrar el reporte final

        banco.mostrarReporte();
    }
}
