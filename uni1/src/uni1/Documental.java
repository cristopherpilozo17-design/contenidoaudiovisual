package uni1;

public class Documental extends ContenidoAudiovisual {

    private String tema;

    public Documental(String titulo, int anio, String tema) {
        super(titulo, anio);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    @Override
    public String mostrarInformacion() {
        return "Documental: " + getTitulo() + " (" + getAnio() + ") - Tema: " + tema;
    }
}