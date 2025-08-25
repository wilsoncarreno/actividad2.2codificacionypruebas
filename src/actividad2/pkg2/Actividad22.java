package actividad2.pkg2;

import notificaciones.NotificacionSMS;
import notificaciones.NotificacionPush;
import notificaciones.NotificacionEmail;
import servicio.ServicioNotificacion;

public class Actividad22 {

    
    public static void main(String[] args) {
        ServicioNotificacion servicioEmail = new ServicioNotificacion(new NotificacionEmail());
        ServicioNotificacion servicioSms = new ServicioNotificacion(new NotificacionSMS());
        ServicioNotificacion servicioPush = new ServicioNotificacion(new NotificacionPush());
        servicioEmail.notificar("Bienvenido al sistema", "usuario@mail.com");
        servicioSms.notificar("Tu código es 1234", "+573001112233");
        servicioPush.notificar("Tienes una nueva alerta", "usuario123");
    }   
}
