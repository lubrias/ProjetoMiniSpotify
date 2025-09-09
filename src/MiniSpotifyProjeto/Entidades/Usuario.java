package MiniSpotifyProjeto.Entidades;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Usuario {
    private String nome;
    private String email;
    private List<Playlist> playlist;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.playlist = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void criarPlaylist(String nomePlaylist) {
        for (Playlist p: this.playlist) {
            if (p.getNome().equalsIgnoreCase(nomePlaylist)) {
                System.out.println("Erro: Você já possui uma playlist com esse nome ' "+ nomePlaylist + "'.");
            }
        }

        Playlist novaPlaylist = new Playlist(nomePlaylist);
        this.playlist.add(novaPlaylist);
        System.out.println("Playlist '"+nomePlaylist+ "' criada com sucesso.");
    }

    public Optional<Playlist> getPlaylistPorNome(String nome) {
        for (Playlist p: this.playlist) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    public void visualizarPlaylist() {
        System.out.println("\n----- Playlists de "+this.nome + "-----");
        if (playlist.isEmpty()) {
            System.out.println("Nenhuma playlist criada ainda.");
        } else {
            for (Playlist p: playlist) {
                System.out.println("- " + p.getNome());
            }
        }
        System.out.println("--------------------------");
    }
}
