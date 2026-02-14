package Blog;

import java.util.ArrayList;
import java.util.List;

public class PostService {
    private List<Post> posts = new ArrayList<>();
    private Long contadorId = 1L;
    
    public Post crearPost(String titulo, String contenido, Usuario autor) {
        if (autor == null) {
            throw new RuntimeException("Debes estar logueado para crear un post");
        }
        Post post = new Post(contadorId++, titulo, contenido, autor);
        posts.add(post);
        autor.addPost(post);
        return post;
    }
    
    public List<Post> listarTodos() {
        return posts;
    }
    
    public Post buscarPorId(Long id) {
        for (Post p : posts) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }
    
    public List<Post> buscarPorAutor(Usuario autor) {
        List<Post> resultado = new ArrayList<>();
        for (Post p : posts) {
            if (p.getAutor().equals(autor)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
    
    public boolean eliminarPost(Long id) {
        Post p = buscarPorId(id);
        if (p != null) {
            posts.remove(p);
            return true;
        }
        return false;
    }
}