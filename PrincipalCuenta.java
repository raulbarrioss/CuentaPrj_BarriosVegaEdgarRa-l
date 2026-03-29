import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {

    private static ArrayList<Cuenta> cuentas = new ArrayList<Cuenta>();
    private static int indiceCuentaActual = -1;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    crearCuenta();
                    break;
                case 2:
                    mostrarCantidadCuentas();
                    break;
                case 3:
                    listarCuentas();
                    break;
                case 4:
                    seleccionarCuentaActual();
                    break;
                case 5:
                    asignarNombreCuentaHabiente();
                    break;
                case 6:
                    depositarCuentaActual();
                    break;
                case 7:
                    retirarCuentaActual();
                    break;
                case 8:
                    consultarSaldoCuentaActual();
                    break;
                case 9:
                    consultarEstadoCuentaActual();
                    break;
                case 10:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

            System.out.println();
        } while (opcion != 10);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("======================================");
        System.out.println("           MENÚ PRINCIPAL");
        System.out.println("======================================");
        System.out.println("1. Crear cuenta");
        System.out.println("2. Conocer la cantidad de cuentas creadas");
        System.out.println("3. Listar cuentas");
        System.out.println("4. Seleccionar cuenta actual");
        System.out.println("5. Asignar nombre del cuenta habiente");
        System.out.println("6. Depositar en la cuenta actual");
        System.out.println("7. Retirar de la cuenta actual");
        System.out.println("8. Consultar saldo de la cuenta actual");
        System.out.println("9. Consultar estado de la cuenta actual");
        System.out.println("10. Salir");
        System.out.println("======================================");
    }

    private static void crearCuenta() {
        System.out.println("Seleccione el tipo de creación:");
        System.out.println("1. Crear cuenta con saldo inicial");
        System.out.println("2. Crear cuenta con nombre y saldo inicial");

        int tipo = leerEntero("Opción: ");

        Cuenta nuevaCuenta;

        switch (tipo) {
            case 1:
                double saldo1 = leerDouble("Ingrese el saldo inicial: ");
                nuevaCuenta = new Cuenta(saldo1);
                cuentas.add(nuevaCuenta);
                indiceCuentaActual = cuentas.size() - 1;
                System.out.println("Cuenta creada correctamente.");
                System.out.println("La cuenta actual ahora es: " + nuevaCuenta.getCodCuenta());
                break;

            case 2:
                sc.nextLine();
                System.out.print("Ingrese el nombre del cuenta habiente: ");
                String nombre = sc.nextLine();
                double saldo2 = leerDouble("Ingrese el saldo inicial: ");
                nuevaCuenta = new Cuenta(nombre, saldo2);
                cuentas.add(nuevaCuenta);
                indiceCuentaActual = cuentas.size() - 1;
                System.out.println("Cuenta creada correctamente.");
                System.out.println("La cuenta actual ahora es: " + nuevaCuenta.getCodCuenta());
                break;

            default:
                System.out.println("Tipo de creación inválido.");
        }
    }

    private static void mostrarCantidadCuentas() {
        System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
    }

    private static void listarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("No existen cuentas creadas todavía.");
            return;
        }

        System.out.println("===== LISTADO DE CUENTAS =====");
        for (int i = 0; i < cuentas.size(); i++) {
            System.out.println("Índice: " + i);
            System.out.println(cuentas.get(i).toString());

            if (i == indiceCuentaActual) {
                System.out.println("*** ESTA ES LA CUENTA ACTUAL ***");
            }

            System.out.println("--------------------------------------");
        }
    }

    private static void seleccionarCuentaActual() {
        if (cuentas.isEmpty()) {
            System.out.println("No existen cuentas creadas para seleccionar.");
            return;
        }

        listarCuentas();
        int indice = leerEntero("Ingrese el índice de la cuenta que desea seleccionar: ");

        if (indice >= 0 && indice < cuentas.size()) {
            indiceCuentaActual = indice;
            System.out.println("Cuenta actual seleccionada correctamente: "
                    + cuentas.get(indiceCuentaActual).getCodCuenta());
        } else {
            System.out.println("La cuenta indicada no existe.");
        }
    }

    private static void asignarNombreCuentaHabiente() {
        if (!existeCuentaActualSeleccionada()) {
            System.out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        sc.nextLine();
        System.out.print("Ingrese el nombre del cuenta habiente: ");
        String nombre = sc.nextLine();

        cuentas.get(indiceCuentaActual).setNombreCuentaHabiente(nombre);
        System.out.println("Nombre asignado correctamente a la cuenta actual.");
    }

    private static void depositarCuentaActual() {
        if (!existeCuentaActualSeleccionada()) {
            System.out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        double monto = leerDouble("Ingrese el monto a depositar: ");
        double saldoActualizado = cuentas.get(indiceCuentaActual).depositar(monto);

        System.out.println("Operación realizada.");
        System.out.println("Saldo actualizado: " + saldoActualizado);
    }

    private static void retirarCuentaActual() {
        if (!existeCuentaActualSeleccionada()) {
            System.out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        double saldoAntes = cuentas.get(indiceCuentaActual).getSaldo();
        double monto = leerDouble("Ingrese el monto a retirar: ");
        double saldoActualizado = cuentas.get(indiceCuentaActual).retirar(monto);

        if (saldoActualizado == saldoAntes) {
            System.out.println("No fue posible realizar el retiro. Verifique fondos suficientes.");
        } else {
            System.out.println("Retiro realizado correctamente.");
        }

        System.out.println("Saldo actual: " + saldoActualizado);
    }

    private static void consultarSaldoCuentaActual() {
        if (!existeCuentaActualSeleccionada()) {
            System.out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        System.out.println("Saldo de la cuenta actual: "
                + cuentas.get(indiceCuentaActual).getSaldo());
    }

    private static void consultarEstadoCuentaActual() {
        if (!existeCuentaActualSeleccionada()) {
            System.out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        System.out.println(cuentas.get(indiceCuentaActual).toString());
    }

    private static boolean existeCuentaActualSeleccionada() {
        return indiceCuentaActual >= 0 && indiceCuentaActual < cuentas.size();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return sc.nextInt();
            } catch (Exception e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                sc.nextLine();
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return sc.nextDouble();
            } catch (Exception e) {
                System.out.println("Entrada inválida. Debe ingresar un número.");
                sc.nextLine();
            }
        }
    }
}