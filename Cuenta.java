import java.time.LocalDate;

public class Cuenta {

    // ===== Atributos de instancia =====
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;

    // ===== Atributo de clase =====
    private static int cantCuentasCreadas = 0;

    // ===== Constructor con 2 parámetros =====
    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = pSaldo;
        this.fechaCreacion = LocalDate.now().toString();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    // ===== Constructor con 1 parámetro =====
    public Cuenta(double pSaldo) {
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
        this.saldo = pSaldo;
        this.nombreCuentaHabiente = "NO ASIGNADO";
        this.fechaCreacion = LocalDate.now().toString();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    // ===== Setter para nombre =====
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    // ===== Getters =====
    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    // ===== Método depositar =====
    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    // ===== Método retirar =====
    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo -= monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    // ===== Método privado validar retiro =====
    private boolean validarRetiro(double monto) {
        return monto > 0 && monto <= saldo;
    }

    // ===== toString =====
    @Override
    public String toString() {
        return "===== ESTADO DE LA CUENTA =====\n" +
               "Código: " + codCuenta + "\n" +
               "Nombre: " + nombreCuentaHabiente + "\n" +
               "Saldo: " + saldo + "\n" +
               "Fecha de creación: " + fechaCreacion + "\n" +
               "Depósitos realizados: " + cantDepositosRealizados + "\n" +
               "Retiros exitosos: " + cantRetirosExitososRealizados + "\n";
    }
}