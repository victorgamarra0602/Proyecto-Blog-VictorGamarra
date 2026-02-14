package Blog;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {
    private List<Usuario> usuarios = new ArrayList<>();
    private Long contadorId = 1L;
    
    public Usuario registrar(String nombre, String email, String password) {
        Usuario usuario = new Usuario(contadorId++, nombre, email, password);
        usuarios.add(usuario);
        return usuario;
    }
    
    public Usuario login(String email, String password) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }
    
    public List<Usuario> listarTodos() {
        return usuarios;
    }
    
    public Usuario buscarPorEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equals(email)) {
                return u;
            }
        }
        return null;
    }
    
    public Usuario buscarPorId(Long id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }
    
    public boolean eliminar(Long id) {
        Usuario u = buscarPorId(id);
        if (u != null) {
            usuarios.remove(u);
            return true;
        }
        return false;
    }
}