package servicio;

import repositorio.EnviarNotificacion;

public class ServicioNotificacion {
    private final EnviarNotificacion enviador;

    public ServicioNotificacion(EnviarNotificacion enviador) {
        this.enviador = enviador;
    }

    public void notificar(String mensaje, String destinatario) {
        enviador.enviar(mensaje, destinatario);
    }
}
