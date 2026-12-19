package sistema.pagos;

public interface Notificacion {
    void enviar(String mensaje);

    class Push implements Notificacion {
        @Override
        public void enviar(String mensaje) {
            System.out.println("[NOTIFICACIÓN PUSH] " + mensaje);
        }
    }

    class SMS implements Notificacion {
        @Override
        public void enviar(String mensaje) {
            System.out.println("[NOTIFICACIÓN SMS] " + mensaje);
        }
    }

    class Correo implements Notificacion {
        @Override
        public void enviar(String mensaje) {
            System.out.println("[NOTIFICACIÓN CORREO] " + mensaje);
        }
    }
}
