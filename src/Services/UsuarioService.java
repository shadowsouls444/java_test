package Services;

import Models.Usuario;

public class UsuarioService {

    private String mensaje; // <-- aquí se guarda el mensaje de error o éxito

    public String getMensaje() {
        return mensaje;
    }

    public boolean registrarUsuario(String usuario, String correo, String password) {

        String[] usuariosExistentes = {"sebasRiveraMenaMorales", "carlitos9095", "sebastian", "user12345678"};
        String[] correosExistentes = {"existente@gmail.com", "admin@domain.com"};

        if (usuario.length() < 6 || usuario.length() > 60) {
            mensaje = "El usuario debe tener entre 6 y 60 caracteres";
            return false;
        }

        if (!usuario.matches("^[a-zA-Z][a-zA-Z0-9]*$") || usuario.contains(" ")) {
            mensaje = "El usuario solo puede contener letras y números, no debe empezar con número ni tener espacios";
            return false;
        }

        for (String user : usuariosExistentes) {
            if (user.equals(usuario)) {
                mensaje = "El usuario ya existe en el sistema";
                return false;
            }
        }

        if (correo.length() < 11 || correo.length() > 60) {
            mensaje = "El correo debe tener entre 11 y 60 caracteres";
            return false;
        }

        if (!correo.matches("^[^@]+@[^@]+\\.[^@]+$")) {
            mensaje = "Formato de correo electrónico inválido";
            return false;
        }

        for (String email : correosExistentes) {
            if (email.equals(correo)) {
                mensaje = "El correo electrónico ya está registrado";
                return false;
            }
        }

        if (password.length() < 8 || password.length() > 60) {
            mensaje = "La contraseña debe tener entre 8 y 60 caracteres";
            return false;
        }

        boolean tieneMayuscula = false, tieneMinuscula = false, tieneNumero = false, tieneEspecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) tieneMayuscula = true;
            else if (Character.isLowerCase(c)) tieneMinuscula = true;
            else if (Character.isDigit(c)) tieneNumero = true;
            else if ("!@#$%^&*()".indexOf(c) >= 0) tieneEspecial = true;
        }

        if (!tieneMayuscula) {
            mensaje = "La contraseña debe contener al menos una letra mayúscula";
            return false;
        }

        if (!tieneMinuscula) {
            mensaje = "La contraseña debe contener al menos una letra minúscula";
            return false;
        }

        if (!tieneNumero) {
            mensaje = "La contraseña debe contener al menos un número";
            return false;
        }

        if (!tieneEspecial) {
            mensaje = "La contraseña debe contener al menos un carácter especial (!@#$%^&*())";
            return false;
        }

        mensaje = "Usuario registrado exitosamente";
        return true;
    }
}
