package Blog;

import java.util.List;

public class ComentarioService {
    private Long contadorId = 1L;
    
    public Comentario comentar(String texto, Usuario autor, Post post) {
        if (autor == null) {
            throw new RuntimeException("Debes estar logueado para comentar");
        }
        if (post == null) {
            throw new RuntimeException("El post no existe");
        }
        if (texto == null || texto.trim().isEmpty()) {
            throw new RuntimeException("El comentario no puede estar vacío");
        }
        Comentario comentario = new Comentario(contadorId++, texto, autor, post);
        post.addComentario(comentario);
        return comentario;
    }
    
    public List<Comentario> listarPorPost(Post post) {
        return post.getComentarios();
    }
}