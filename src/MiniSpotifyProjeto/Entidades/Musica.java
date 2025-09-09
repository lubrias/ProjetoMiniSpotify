package MiniSpotifyProjeto.Entidades;

public class Musica extends Midias {
    public Musica(String titulo, String artista, double duracao, Genero genero) {
        super(titulo, artista, duracao, genero);
    }
    @Override
    public String toString() {
        return "[Música]" + super.toString();
    }
}
