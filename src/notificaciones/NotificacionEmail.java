package notificaciones;

import repositorio.EnviarNotificacion;

public class NotificacionEmail implements EnviarNotificacion{
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println(" Enviando EMAIL a " + destinatario + ": " + mensaje);
    }
}
