package uni1;

public class SerieTV extends ContenidoAudiovisual {

    private int temporadas;

    public SerieTV(String titulo, int anio, int temporadas) {
        super(titulo, anio);
        this.temporadas = temporadas;
    }

    public int getTemporadas() {
        return temporadas;
    }

    @Override
    public String mostrarInformacion() {
        return "Serie TV: " + getTitulo() + " (" + getAnio() + ") - Temporadas: " + temporadas;
    }
}
