package sistema.pagos;

public interface Reembolsable {
    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("[POLÍTICA REEMBOLSO] Ventana estándar de devolución: 30 días calendario.");
    }
}