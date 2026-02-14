package Blog;

import java.util.Date;

public class Comentario {
    private Long id;
    private String texto;
    private Date fecha;
    private Usuario autor;
    private Post post;
    
    public Comentario() {}
    
    public Comentario(Long id, String texto, Usuario autor, Post post) {
        this.id = id;
        this.texto = texto;
        this.autor = autor;
        this.post = post;
        this.fecha = new Date();
    }
    
    public Long getId() {
        return id;
    }
    
    public String getTexto() {
        return texto;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public Usuario getAutor() {
        return autor;
    }
    
    public Post getPost() {
        return post;
    }
    
    public void setTexto(String texto) {
        this.texto = texto;
    }
}