package Estructura;

public class EventoPrivado extends Evento {

    public EventoPrivado(String nombre, String fecha, Lugar lugar, int maxModelos, int maxFotografos) {
        super(nombre, fecha, lugar, TipoEvento.PRIVADO, maxModelos, maxFotografos);
    }

    @Override
    public void mostrarDetalles() {
        mostrarInformacion();
    }
}
