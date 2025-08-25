package notificaciones;

import repositorio.EnviarNotificacion;

public class NotificacionPush implements EnviarNotificacion{
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println("🔔 Enviando PUSH a " + destinatario + ": " + mensaje);
    }
}
