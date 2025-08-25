package notificaciones;

import repositorio.EnviarNotificacion;

public class NotificacionSMS implements EnviarNotificacion{
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println(" Enviando SMS a " + destinatario + ": " + mensaje);
    }
}
