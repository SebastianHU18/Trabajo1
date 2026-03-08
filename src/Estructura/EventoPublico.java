package Estructura;

public class EventoPublico extends Evento {

    public EventoPublico(String nombre, String fecha, Lugar lugar, int maxModelos, int maxFotografos) {
        super(nombre, fecha, lugar, TipoEvento.PUBLICO, maxModelos, maxFotografos);
    }

    @Override
    public void mostrarDetalles() {
        mostrarInformacion();
    }
}