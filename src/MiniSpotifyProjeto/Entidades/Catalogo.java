package MiniSpotifyProjeto.Entidades;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private static final List<Midias> midiasDisponiveis = new ArrayList<>();


    public static void adicionarMidia(Midias midia) {
        if (midia != null) {
            midiasDisponiveis.add(midia);
        }
    }

    public static List<Midias> getMidiasDisponiveis() {
        return new ArrayList<>(midiasDisponiveis);
    }

    public static List<Midias> buscarPorTitulo(String titulo) {
        List<Midias> midiasEncontradas = new ArrayList<>();

        for (Midias midia : midiasDisponiveis) {
            if (midia.getTitulo().equalsIgnoreCase(titulo)) {
                midiasEncontradas.add(midia);
            }
        }
        return midiasEncontradas;
    }
}
