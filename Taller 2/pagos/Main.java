package sistema.pagos;

public class Main {
    public static void main(String[] args) {
        MetodoPago[] metodos = new MetodoPago[2];
        metodos[0] = new TarjetaCredito("Ana Gómez", 500.0, 1000.0);
        metodos[1] = new TransferenciaBancaria("Carlos Ruiz", 300.0);

        for (int i = 0; i < metodos.length; i++) {
            metodos[i].procesarPago(200.0);
        }

        metodos[0].procesarPago(100.0, "EUR");

        Notificacion.Push push = new Notificacion.Push();
        Notificacion.SMS sms = new Notificacion.SMS();
        Notificacion.Correo correo = new Notificacion.Correo();

        push.enviar("Se ha procesado una operación.");
        sms.enviar("Se ha registrado un movimiento en su cuenta.");
        correo.enviar("Consulte el comprobante de su operación.");

        for (int i = 0; i < metodos.length; i++) {
            if (metodos[i] instanceof Reembolsable) {
                Reembolsable r = (Reembolsable) metodos[i];
                r.mostrarPoliticaReembolso();
                r.reembolsar(75.0);
            } else {
                System.out.println("[NO REEMBOLSABLE] " + metodos[i].idAuditoria + " (" + metodos[i].getTitular() + ") no admite reversiones.");
            }
        }
    }
}