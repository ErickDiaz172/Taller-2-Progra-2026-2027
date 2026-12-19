package sistema.pagos;

import java.util.Random;

public abstract class MetodoPago {
    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;
    public static int totalMetodosCreados;

    static {
        totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        String codigo = "";
        for (int i = 0; i < 8; i++) {
            int indice = random.nextInt(caracteres.length());
            codigo += caracteres.charAt(indice);
        }
        this.idAuditoria = "AUD-" + codigo;
        totalMetodosCreados++;
        System.out.println("[AUDITORÍA INSTANCIA] Correlativo: " + totalMetodosCreados + " | ID: " + this.idAuditoria);
    }

    public MetodoPago(String titular, double saldo) {
        this.titular = titular;
        this.saldoDisponible = saldo;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {
        double tasa = 1.0;
        String divisa = "USD";
        if (moneda != null && !moneda.trim().isEmpty()) {
            divisa = moneda.toUpperCase();
            if (divisa.equals("EUR")) {
                tasa = 1.10;
            } else if (divisa.equals("MXN")) {
                tasa = 0.055;
            }
        }
        double montoConvertido = monto * tasa;
        System.out.println("[MULTIMONEDA] " + idAuditoria +  " | Original: " + formatoMonto(monto) + " " + divisa + " | Tasa: " + formatoTasa(tasa) + " | Convertido: " + formatoMonto(montoConvertido) + " USD");
        return procesarPago(Math.round(montoConvertido * 100.0) / 100.0);
    }

    protected static String formatoMonto(double valor) {
        return String.format(java.util.Locale.US, "%.2f", valor);
    }

    protected static String formatoTasa(double valor) {
        return String.format(java.util.Locale.US, "%.3f", valor);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }
}