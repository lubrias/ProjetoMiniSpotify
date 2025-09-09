package MiniSpotifyProjeto.Entidades;


import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String nome;
    private List<Midias> midias;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Midias> getMidias() {
        return new ArrayList<>(midias);
    }

    public void setMidias(List<Midias> midias) {
        this.midias = midias;
    }

    public Playlist(String nome) {
        this.nome = nome;
        this.midias = new ArrayList<>();
    }

    public void adicionarMidia(Midias midia) {
        if (midia != null) {
            this.midias.add(midia);
            System.out.println("'" + midia.getTitulo() + "' adicionado(a) com sucesso à playlist '" + this.nome + "'.");
        }
    }

    public void removerMidia(Midias midia) {
        if (this.midias.remove(midia)) {
            System.out.println("'" + midia.getTitulo() + "' removido(a) com sucesso da playlist '" + this.nome + "'.");
        } else {
            System.out.println("Mídia não encontrada nesta playlist.");
        }
    }

    public double calcularDuracaoTotal() {
        double duracaoTotal = 0.0;
        for (Midias midia : this.midias) {
            duracaoTotal += midia.getDuracao();
        }
        return duracaoTotal;
    }

    public void exibirMidias() {
        System.out.println("\n---- Músicas na Playlist: " + this.nome + "-------");
        if (midias.isEmpty()) {
            System.out.println("A playlist está vazia.");
        } else {
            int index = 1;
            for (Midias midia: this.midias) {
                System.out.println(index + ". " + midia.toString());
                index++;
            }
        }
        System.out.printf("Duração total: %.2f minutos\n", calcularDuracaoTotal());
        System.out.println("-------------------------------");
    }
}
