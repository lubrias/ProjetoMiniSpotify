package MiniSpotifyProjeto.Visualizadores;

import MiniSpotifyProjeto.Entidades.*;

import java.util.*;

public class Menu {
    private static final Map<String, Usuario> usuarios = new HashMap<>();
    private static Usuario usuarioLogado = null;
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        inicializarCatalogo();


        while (true) {
            if (usuarioLogado == null) {
                exibirMenuLogin();
            } else {
                exibirMenuPrincipal();
            }
        }
    }

    // Caso nenhum usuário esteja "logado", o Menu será exibido.
    private static void exibirMenuLogin() {
        System.out.println("\n------- BEM VINDO AO MINI SPOTIFY");
        System.out.println("1. Cadastrar novo usuário");
        System.out.println("2. Fazer Login");
        System.out.println("3. Sair");


        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    cadastrarUsuario();
                    break;
                case 2:
                    fazerLogin();
                    break;
                case 3:
                    System.out.println("Obrigado por usar o Mini Spotify. Até logo!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Por favor, digite um número válido.");
            scanner.nextLine();
        }
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n ====== MENU PRINCIPAL ======");
        System.out.println("Olá, "+ usuarioLogado.getNome() + "!");
        System.out.println("\n--- Músicas ---");
        System.out.println("1. Buscar músicas no catálogo.");
        System.out.println("2. Adicionar música a uma playlist.");
        System.out.println("--- Playlists ---");
        System.out.println("3. Criar nova playlist.");
        System.out.println("4. Visualizar minhas playlists.");
        System.out.println("5. Ver detalhes de uma playlist.");
        System.out.println("\n--- Sistema ---");
        System.out.println("6. Fazer logout.");
        System.out.println("Escolha uma opção: ");

        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    buscarMusicas();
                    break;
                case 2:
                    adicionarMusicaPlaylist();
                    break;
                case 3:
                    System.out.println("Digite o nome da nova Playlist: ");
                    String nomePlaylist = scanner.nextLine();
                    usuarioLogado.criarPlaylist(nomePlaylist);
                case 4:
                    usuarioLogado.visualizarPlaylist();
                    break;
                case 5:
                    verDetalhesPlaylist();
                    break;
                case 6:
                    usuarioLogado = null;
                    System.out.println("Logout realizado com sucesso");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Por favor, digite um número válido.");
            scanner.nextLine();
        }
    }

    private static void cadastrarUsuario() {
        System.out.println("\n--- Cadastro de Novo Usuário ---");
        System.out.print("Digite o seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o seu e-mail: ");
        String email = scanner.nextLine();

        if (usuarios.containsKey(email)) {
            System.out.println("Erro: Este e-mail já está cadastrado.");
        } else {
            Usuario novoUsuario = new Usuario(nome, email);
            usuarios.put(email, novoUsuario);
            System.out.println("Usuário cadastrado com sucesso!");
        }
    }

    private static void fazerLogin() {
        System.out.println("\n--- Login ---");
        System.out.print("Digite o seu e-mail: ");
        String email = scanner.nextLine();

        Usuario usuario = usuarios.get(email);
        if (usuario != null) {
            usuarioLogado = usuario;
            System.out.println("Login bem sucedido! Bem vindo(a), "+ usuarioLogado.getNome() + ".");
        } else {
            System.out.println("Erro: E-mail não encontrado.");
        }
    }

    private static void buscarMusicas() {
        System.out.println("\n--- Buscar músicas ---");
        System.out.println("Digite o título da música: ");
        String titulo = scanner.nextLine();

        List<Midias> resultados = Catalogo.buscarPorTitulo(titulo);

        if (resultados.isEmpty()) {
            System.out.println("Nenhuma música encontrada com o título: '"+ titulo + "'.");
        } else {
            System.out.println("Resultados da busca: ");
            for (int i = 0; i < resultados.size(); i++) {
                System.out.println((i+1) + ". " + resultados.get(i).toString());
            }
        }
    }

    private static void adicionarMusicaPlaylist() {
        System.out.println("\n--- Adicionar Música à Playlist ---");
        System.out.println("Digite o nome da playlist: ");
        String nomePlaylist = scanner.nextLine();

        //Busca a playlist usando Optional
        Optional<Playlist> optionalPlaylist = usuarioLogado.getPlaylistPorNome(nomePlaylist);

        if (optionalPlaylist.isPresent()) {
            // Se a playlist existe, pega-se o objeto de dentro do Optional
            Playlist playlist = optionalPlaylist.get();

            System.out.print("Digite o título da música que deseja adicionar: ");
            String nomeMusica = scanner.nextLine();
            List<Midias> musicasEncontradas = Catalogo.buscarPorTitulo(nomeMusica);

            if (musicasEncontradas.isEmpty()) {
                System.out.println("Música não encontrada no catálogo.");
            } else if (musicasEncontradas.size() == 1) {
                // Caso seja apenas 1, será adicionada diretamente
                playlist.adicionarMidia(musicasEncontradas.get(0));
            } else {
                System.out.println("Várias músicas encontradas. Qual delas você quer adicionar?");
                for (int i = 0; i < musicasEncontradas.size(); i++) {
                    System.out.println((i+1) +". "+ musicasEncontradas.get(i).toString());
                }
                System.out.println("Escolha o número: ");
                int escolha = scanner.nextInt();
                scanner.nextLine();
                if (escolha > 0 && escolha <= musicasEncontradas.size()) {
                    playlist.adicionarMidia(musicasEncontradas.get(escolha - 1));
                    System.out.println("Música '"+ nomeMusica + "' adicionada com sucesso!");
                } else {
                    System.out.println("Escolha inválida.");
                }
            }
        } else {
            System.out.println("Erro: Playlist ' "+ nomePlaylist + "' não encontrada.");
        }
    }

    private static void verDetalhesPlaylist() {
        System.out.println("\n--- Ver detalhes da Playlist ---");
        System.out.print("Digite o nome da playlist que você deseja ver: ");
        String nomePlaylist = scanner.nextLine();

        Optional<Playlist> optionalPlaylist = usuarioLogado.getPlaylistPorNome(nomePlaylist);

        if (optionalPlaylist.isPresent()) {
            Playlist playlist = optionalPlaylist.get();
            playlist.exibirMidias();
        } else {
            System.out.println("Erro: Playlist '" + nomePlaylist+ "' não encontrada.");
        }
    }

    private static void inicializarCatalogo() {
        Catalogo.adicionarMidia(new Musica("Bohemian Rhapsody", "Queen", 5.55, Genero.ROCK));
        Catalogo.adicionarMidia(new Musica("Stairway to Heaven", "Led Zeppelin", 8.02, Genero.ROCK));
        Catalogo.adicionarMidia(new Musica("Billie Jean", "Michael Jackson", 4.54, Genero.POP));
        Catalogo.adicionarMidia(new Musica("Garota de Ipanema", "Tom Jobim", 5.23, Genero.MPB));
        Catalogo.adicionarMidia(new Musica("So What", "Miles Davis", 9.22, Genero.JAZZ));
        Catalogo.adicionarMidia(new Podcast("Nerdcast", "Jovem Nerd", 95.0, "RPG Cyberpunk"));
        System.out.println("Catálogo de mídias inicializado.");
    }
}
