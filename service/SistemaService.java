package service;

import model.Evento;
import model.Usuario;
import util.ArquivoUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SistemaService {

    private List<Usuario> usuarios = new ArrayList<>();
    private List<Evento> eventos = new ArrayList<>();

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // CONSTRUTOR → carrega dados ao iniciar
    public SistemaService() {
        carregarEventos();
    }

    // ================= USUÁRIO =================

    public void cadastrarUsuario(String nome, String email, String senha) {
        usuarios.add(new Usuario(nome, email, senha));
        System.out.println("Usuário cadastrado!");
    }

    // ================= EVENTO =================

    public void cadastrarEvento(String nome, String endereco, String categoria,
                                LocalDateTime horario, String descricao) {

        Evento evento = new Evento(nome, endereco, categoria, horario, descricao);
        eventos.add(evento);

        salvarEventos(); // 🔥 salva automaticamente

        System.out.println("Evento cadastrado!");
    }

    public void listarEventos() {
        for (int i = 0; i < eventos.size(); i++) {
            Evento e = eventos.get(i);

            if (e.getHorario().isBefore(LocalDateTime.now())) {
                System.out.println(i + " - " + e + " (Já ocorreu)");
            } else {
                System.out.println(i + " - " + e);
            }
        }
    }

    public void participarEvento(int eventoIndex, int usuarioIndex) {
        Evento evento = eventos.get(eventoIndex);
        Usuario usuario = usuarios.get(usuarioIndex);

        evento.adicionarParticipante(usuario);

        System.out.println("Participação confirmada!");
    }

    public void cancelarParticipacao(int eventoIndex, int usuarioIndex) {
        Evento evento = eventos.get(eventoIndex);
        Usuario usuario = usuarios.get(usuarioIndex);

        evento.removerParticipante(usuario);

        System.out.println("Participação cancelada!");
    }

    // ================= PERSISTÊNCIA =================

    private void salvarEventos() {
        List<String> lista = new ArrayList<>();

        for (Evento e : eventos) {
            String texto =
                    e.getNome() + ";" +
                    e.getHorario().format(formatter);

            lista.add(texto);
        }

        ArquivoUtil.salvar(lista);
    }

    private void carregarEventos() {
        List<String> dados = ArquivoUtil.ler();

        for (String linha : dados) {
            try {
                String[] partes = linha.split(";");

                String nome = partes[0];
                LocalDateTime horario = LocalDateTime.parse(partes[1], formatter);

                Evento evento = new Evento(
                        nome,
                        "Endereço padrão",
                        "Categoria padrão",
                        horario,
                        "Descrição padrão"
                );

                eventos.add(evento);

            } catch (Exception e) {
                System.out.println("Erro ao carregar evento: " + linha);
            }
        }
    }

    // ================= GETS =================

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Evento> getEventos() {
        return eventos;
    }
}
