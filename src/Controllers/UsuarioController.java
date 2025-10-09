package Controllers;

import Services.UsuarioService;


public class UsuarioController {

    public UsuarioService usuarioService;

    public UsuarioController() {

        this.usuarioService = new UsuarioService();

    }
    
    public boolean registro(String usuario, String correo, String password) {
        return usuarioService.registrarUsuario(usuario, correo, password);
    }

    public String getMensaje() {
        return usuarioService.getMensaje();
    }

}
