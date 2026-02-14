package Blog;

public class Main {
    public static void main(String[] args) {
        UsuarioService usuarioService = new UsuarioService();
        PostService postService = new PostService();
        ComentarioService comentarioService = new ComentarioService();
        
        Usuario ana = usuarioService.registrar("Ana", "ana@email.com", "1234");
        System.out.println("Usuario registrado: " + ana.getNombre());
        
        Usuario logueado = usuarioService.login("ana@email.com", "1234");
        
        if (logueado != null) {
            System.out.println("Login exitoso: " + logueado.getNombre());
            
            Post post = postService.crearPost("Mi primer post", "Hola mundo!", logueado);
            System.out.println("Post creado: " + post.getTitulo());
            
            Comentario comentario = comentarioService.comentar("Muy buen post!", logueado, post);
            System.out.println("Comentario: " + comentario.getTexto());
            
            System.out.println("\nPosts:");
            for (Post p : postService.listarTodos()) {
                System.out.println(" - " + p.getTitulo() + " (" + p.getComentarios().size() + " comentarios)");
            }
        }
    }
}