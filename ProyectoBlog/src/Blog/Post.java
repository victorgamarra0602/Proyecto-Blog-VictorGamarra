package Blog;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Post {
    private Long id;
    private String titulo;
    private String contenido;
    private Date fecha;
    private Usuario autor;
    public List<Comentario> comentarios = new ArrayList<>();
    
    public Post() {}
    
    public Post(Long id, String titulo, String contenido, Usuario autor) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.autor = autor;
        this.fecha = new Date();
    }
    
    public Long getId() {
        return id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getContenido() {
        return contenido;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public Usuario getAutor() {
        return autor;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    
    public void addComentario(Comentario comentario) {
        comentarios.add(comentario);
    }
    
    public List<Comentario> getComentarios() {
        return comentarios;
    }
}