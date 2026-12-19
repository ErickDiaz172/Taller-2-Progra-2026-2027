package sistema.pagos;

public class TarjetaCredito extends MetodoPago implements Reembolsable {
    private double limiteCredito;

    public TarjetaCredito(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limiteCredito = limite;
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("[RECHAZADO] " + idAuditoria + " (" + titular + ") | Monto inválido.");
            return false;
        }
        double capacidadTotal = saldoDisponible + limiteCredito;
        if (monto > capacidadTotal) {
            System.out.println("[RECHAZADO] " + idAuditoria + " (" + titular + ") | Límite superado.");
            return false;
        }
        saldoDisponible = saldoDisponible - monto;
        System.out.println("[APROBADO] " + idAuditoria + " (" + titular + ") | Cargo: " + formatoMonto(monto) + " USD | Saldo: " + formatoMonto(saldoDisponible) + " USD");
        return true;
    }

    @Override
    public boolean reembolsar(double monto) {
        if (monto <= 0) {
            System.out.println("[REEMBOLSO RECHAZADO] " + idAuditoria + " (" + titular + ") | Monto inválido.");
            return false;
        }
        saldoDisponible = saldoDisponible + monto;
        System.out.println("[COMPROBANTE REINTEGRO] " + idAuditoria + " (" + titular + ") | Reembolsado: " + formatoMonto(monto) + " USD | Saldo: " + formatoMonto(saldoDisponible) + " USD");
        return true;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}