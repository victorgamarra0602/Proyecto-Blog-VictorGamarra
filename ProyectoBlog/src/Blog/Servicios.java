package Blog;

import java.util.ArrayList;
import java.util.List;
import Blog.Post;        
import Blog.Comentario;  

class UsuarioService {
    private List<Usuario> usuarios = new ArrayList<>();
    private Long contadorId = 1L;
    
    public Usuario registrar(String nombre, String email, String password) {
        Usuario u = new Usuario(contadorId++, nombre, email, password);
        usuarios.add(u);
        return u;
    }
    
    public Usuario login(String email, String password) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

class PostService {
    private List<Post> posts = new ArrayList<>();
    private Long contadorId = 1L;
    
    public Post crearPost(String titulo, String contenido, Usuario autor) {
        if (autor == null) throw new RuntimeException("Debes estar logueado");
        Post p = new Post(contadorId++, titulo, contenido, autor);
        posts.add(p);
        autor.addPost(p);
        return p;
    }
    
    public List<Post> listarTodos() { return posts; }
    
    public Post buscarPorId(Long id) {
        for (Post p : posts) if (p.getId().equals(id)) return p;
        return null;
    }

class ComentarioService {
    private Long contadorId = 1L;
    
    public Comentario comentar(String texto, Usuario autor, Post post) {
        if (autor == null) throw new RuntimeException("Debes estar logueado");
        if (post == null) throw new RuntimeException("Post no existe");
        Comentario c = new Comentario(contadorId++, texto, autor, post);
        post.addComentario(c);
        return c;
    }
}
}
}

