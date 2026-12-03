# Simulador de Cuentas Bancarias

## Descripción
sistema en consola desarrollada en Java que simula la administración de cuentas bancarias mediante operaciones de creación, depósitos, retiros y transferencias.

## Tecnologías
- Java 
- Programación Orientada a Objetos (POO).
- Colecciones de Java.

## Estructura del proyecto

- `Cuenta.java`: clase abstracta que define los atributos y métodos generales de las cuentas.
- `CuentaAhorros.java`: implementa las reglas de retiro de una cuenta de ahorros.
- `CuentaCorriente.java`: implementa retiros con comisión y límite de sobregiro.
- `Banco.java`: administra las cuentas y procesa las operaciones.
- `Main.java`: ejecuta el programa y contiene los datos de prueba.

## Funcionalidades
- Creación de cuentas de ahorros y corrientes.
- Depósitos y retiros.
- Transferencias entre cuentas.
- Comisión de $2.000 COP por retiro en cuenta corriente.
- Límite de sobregiro de $500.000 COP.
- Validación de operaciones.
- Registro de operaciones rechazadas.
- Reporte de saldos ordenados de mayor a menor.

## Ejecución

1. Abrir el proyecto en Visual Studio Code.
2. Ejecutar `Main.java`.
3. Consultar los resultados en la terminal.

## Decisiones de desarrollo
- Se utiliza una clase abstracta para representar las cuentas.
- Se aplica herencia y polimorfismo para diferenciar las reglas de retiro.
- Se utiliza `HashMap` para almacenar las cuentas.
- Se utiliza `ArrayList` para registrar operaciones rechazadas.
- Los valores monetarios se manejan como números enteros en pesos colombianos (COP).
