package sistema.pagos;

public class TransferenciaBancaria extends MetodoPago {
    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("[RECHAZADO] " + idAuditoria + " (" + titular + ") | Monto inválido.");
            return false;
        }
        double costoTotal = monto + COMISION_FIJA;
        if (saldoDisponible < costoTotal) {
            System.out.println("[RECHAZADO] " + idAuditoria + " (" + titular + ") | Fondos insuficientes.");
            return false;
        }
        saldoDisponible = saldoDisponible - costoTotal;
        System.out.println("[APROBADO] " + idAuditoria + " (" + titular + ") | Nominal: " + formatoMonto(monto) + " USD + Comisión: " + formatoMonto(COMISION_FIJA) + " USD = " + formatoMonto(costoTotal) + " USD | Saldo: " + formatoMonto(saldoDisponible) + " USD");
        return true;
    }
}