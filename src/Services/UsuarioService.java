package Services;

import Models.Usuario;

public class UsuarioService {

    public boolean registrarUsuario(String usuario, String correo, String password) {

        // BD quemada - usuarios existentes
        String[] usuariosExistentes = {"sebasRiveraMenaMorales", "carlitos9095", "sebastian"};
        String[] correosExistentes = {"existente@gmail.com", "admin@domain.com"};

        // Validar longitud usuario
        if (usuario.length() < 6 || usuario.length() > 60) {
            System.out.println("El usuario debe tener entre 6 a 60 caracteres");
            return false;
        }

        // Validar formato usuario (solo letras y números, no comienza con número)
        if (!usuario.matches("^[a-zA-Z][a-zA-Z0-9]*$") || usuario.contains(" ")) {
            System.out.println("Formato incorrecto del campo usuario: solo puede contener letras y números, no puede comenzar con número y no debe contener espacios");
            return false;
        }

        // Verificar si usuario existe en BD quemada
        for (String user : usuariosExistentes) {
            if (user.equals(usuario)) {
                System.out.println("El usuario ya existe en el sistema");
                return false;
            }
        }

        // Validar longitud correo
        if (correo.length() < 11 || correo.length() > 60) {
            System.out.println("El correo debe tener entre 11 a 60 caracteres");
            return false;
        }

        // Validar formato correo
        if (!correo.matches("^[^@]+@[^@]+\\.[^@]+$") || correo.split("@").length != 2) {
            System.out.println("Formato de correo electrónico inválido");
            return false;
        }

        // Verificar si correo existe en BD quemada
        for (String email : correosExistentes) {
            if (email.equals(correo)) {
                System.out.println("El correo electrónico ya está registrado en el sistema");
                return false;
            }
        }

        // Validar longitud password
        if (password.length() < 8 || password.length() > 60) {
            System.out.println("La contraseña debe tener entre 8 a 60 caracteres");
            return false;
        }

        // Validar complejidad password
        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            } else if ("!@#$%^&*()".indexOf(c) >= 0) {
                tieneEspecial = true;
            }
        }

        if (!tieneMayuscula) {
            System.out.println("La contraseña debe contener al menos una letra mayúscula");
            return false;
        }

        if (!tieneMinuscula) {
            System.out.println("La contraseña debe contener al menos una letra minúscula");
            return false;
        }

        if (!tieneNumero) {
            System.out.println("La contraseña debe contener al menos un número");
            return false;
        }

        if (!tieneEspecial) {
            System.out.println("La contraseña debe contener al menos un carácter especial (!@#$%^&*())");
            return false;
        }

        // Si pasa todas las validaciones - registro exitoso
        System.out.println("Usuario registrado exitosamente");
        return true;
    }

}
