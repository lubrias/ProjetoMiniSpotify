package MiniSpotifyProjeto.Entidades;

public class Podcast extends Midias {
    private String tema;

    public Podcast(String titulo, String artista, double duracao, String tema) {
        super(titulo, artista, duracao, Genero.OUTRO);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    @Override
    public String toString() {
        return String.format("[Podcast] Título: %s, Apresentador: %s, Duração: %.2f min, Tema: %s",
                getTitulo(), getArtista(), getDuracao(), getTema());
    }
}
