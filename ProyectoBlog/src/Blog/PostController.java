package Blog;

import Blog.Post;
import Blog.Usuario;
import Blog.PostService;
import Blog.ComentarioService;

public class PostController {
    private PostService postService = new PostService();
    private ComentarioService comentarioService = new ComentarioService();
    
    public void crearPost(String titulo, String contenido, Usuario autor) {
        System.out.println("Creando nuevo post...");
        
        if (titulo == null || titulo.isEmpty()) {
            System.out.println("Error: Título requerido");
            return;
        }
        
        Post post = postService.crearPost(titulo, contenido, autor);
        
        System.out.println("✓ Post creado: " + post.getTitulo());
    }
    
    public void comentar(Long postId, String texto, Usuario autor) {
        System.out.println("Comentando...");
        
        Post post = postService.buscarPorId(postId);
        
        comentarioService.comentar(texto, autor, post);
        
       
        System.out.println("✓ Comentario guardado");
    }
}