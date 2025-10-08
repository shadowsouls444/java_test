/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import Services.UsuarioService;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author ANGEL
 */
public class JUnitTestUsuario {

    public JUnitTestUsuario() {
    }

    private UsuarioService usuarioService;

    @Before
    public void setUp() {
        usuarioService = new UsuarioService();
    }

    // ===== PRUEBAS PARA VALIDACIÓN DE USUARIO =====
    @Test
    public void testRegistroExitoso() {
        // Camino: Todas las validaciones pasan
        assertTrue(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioLongitudMenor6() {
        // Camino: Longitud usuario < 6
        assertFalse(usuarioService.registrarUsuario(
                "user",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioLongitudMayor60() {
        // Camino: Longitud usuario > 60
        String usuarioLargo = "usuario123456789012345678901234567890123456789012345678901"; // 61 caracteres
        assertFalse(usuarioService.registrarUsuario(
                usuarioLargo,
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioLongitudExacta6() {
        // Valor límite: Longitud exacta 6
        assertTrue(usuarioService.registrarUsuario(
                "user12",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioLongitudExacta60() {
        // Valor límite: Longitud exacta 60
        String usuarioLargo = "usuario1234567890123456789012345678901234567890123456789"; // 60 caracteres
        assertTrue(usuarioService.registrarUsuario(
                usuarioLargo,
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioConCaracteresEspeciales() {
        // Camino: Formato usuario inválido (caracteres especiales)
        assertFalse(usuarioService.registrarUsuario(
                "user@123",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioConEspacios() {
        // Camino: Formato usuario inválido (espacios)
        assertFalse(usuarioService.registrarUsuario(
                "user name",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioComienzaConNumero() {
        // Camino: Formato usuario inválido (comienza con número)
        assertFalse(usuarioService.registrarUsuario(
                "1usuario",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioYaExiste() {
        // Camino: Usuario existe en BD quemada
        assertFalse(usuarioService.registrarUsuario(
                "sebastian",
                "nuevo@correo.com",
                "Password123!"
        ));
    }

    // ===== PRUEBAS PARA VALIDACIÓN DE CORREO =====
    @Test
    public void testCorreoLongitudMenor11() {
        // Camino: Longitud correo < 11
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "a@b.c",
                "Password123!"
        ));
    }

    @Test
    public void testCorreoLongitudMayor60() {
        // Camino: Longitud correo > 60
        String correoLargo = "usuariomuylargocorreoelectronico1234567890@dominio.com"; // 61 caracteres
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                correoLargo,
                "Password123!"
        ));
    }

    @Test
    public void testCorreoLongitudExacta11() {
        // Valor límite: Longitud exacta 11
        assertTrue(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "ab@cd.efgh",
                "Password123!"
        ));
    }

    @Test
    public void testCorreoSinArroba() {
        // Camino: Formato correo inválido (sin @)
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "usuariodominio.com",
                "Password123!"
        ));
    }

    @Test
    public void testCorreoMultiplesArrobas() {
        // Camino: Formato correo inválido (múltiples @)
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "usuario@dominio@com",
                "Password123!"
        ));
    }

    @Test
    public void testCorreoSinDominio() {
        // Camino: Formato correo inválido (sin dominio)
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "usuario@",
                "Password123!"
        ));
    }

    @Test
    public void testCorreoSinExtension() {
        // Camino: Formato correo inválido (sin extensión)
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "usuario@dominio",
                "Password123!"
        ));
    }

    @Test
    public void testCorreoYaExiste() {
        // Camino: Correo existe en BD quemada
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "existente@gmail.com",
                "Password123!"
        ));
    }

    // ===== PRUEBAS PARA VALIDACIÓN DE CONTRASEÑA =====
    @Test
    public void testPasswordLongitudMenor8() {
        // Camino: Longitud password < 8
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "Abc12!"
        ));
    }

    @Test
    public void testPasswordLongitudMayor60() {
        // Camino: Longitud password > 60
        String passwordLargo = "Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!"; // 61 caracteres
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                passwordLargo
        ));
    }

    @Test
    public void testPasswordLongitudExacta8() {
        // Valor límite: Longitud exacta 8
        assertTrue(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "Abc1234!"
        ));
    }

    @Test
    public void testPasswordLongitudExacta60() {
        // Valor límite: Longitud exacta 60
        String passwordLargo = "Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!Abc12!"; // 60 caracteres
        assertTrue(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                passwordLargo
        ));
    }

    @Test
    public void testPasswordSinMayusculas() {
        // Camino: Password sin mayúsculas
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "password123!"
        ));
    }

    @Test
    public void testPasswordSinMinusculas() {
        // Camino: Password sin minúsculas
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "PASSWORD123!"
        ));
    }

    @Test
    public void testPasswordSinNumeros() {
        // Camino: Password sin números
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "Password!"
        ));
    }

    @Test
    public void testPasswordSinCaracteresEspeciales() {
        // Camino: Password sin caracteres especiales
        assertFalse(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "Password123"
        ));
    }

    @Test
    public void testPasswordConCaracteresEspecialesValidos() {
        // Camino: Password con caracteres especiales válidos
        assertTrue(usuarioService.registrarUsuario(
                "nuevoUsuario",
                "nuevo@correo.com",
                "Password123@"
        ));
    }

    // ===== PRUEBAS DE COMBINACIÓN =====
    @Test
    public void testMultiplesErrores() {
        // Camino: Múltiples validaciones fallan
        assertFalse(usuarioService.registrarUsuario(
                "user", // usuario corto
                "correo", // correo inválido
                "pass" // password corto
        ));
    }

    @Test
    public void testUsuarioYCorreoExistentes() {
        // Camino: Usuario y correo ya existen
        assertFalse(usuarioService.registrarUsuario(
                "sebastian",
                "existente@gmail.com",
                "Password123!"
        ));
    }

    @Test
    public void testUsuarioValidoConTodosLosCasos() {
        // Caso completo: usuario válido con diferentes combinaciones
        assertTrue(usuarioService.registrarUsuario(
                "Angel2024",
                "angel.david@universidad.edu.co",
                "SecurePass123!"
        ));
    }

    @Test
    public void testUsuarioExactamente60Caracteres() {
        String usuario60 = "user5678901234567890123456789012345678901234567890123456789";
        assertEquals(60, usuario60.length());
        assertTrue(usuarioService.registrarUsuario(usuario60, "test@email.com", "Password123!"));
    }

    @Test
    public void testCorreoExactamente60Caracteres() {
        String correo60 = "user12345678901234567890123456789012345@domain.com";
        assertTrue(correo60.length() <= 60);
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario", correo60, "Password123!"));
    }

    @Test
    public void testPasswordExactamente60Caracteres() {
        String password60 = "Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!Abc123!Abc12!";
        assertEquals(60, password60.length());
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario", "test@email.com", password60));
    }

    @Test
    public void testUsuarioConGuionBajo() {
        // Guion bajo debería ser permitido
        assertTrue(usuarioService.registrarUsuario("user_name", "test@email.com", "Password123!"));
    }

    @Test
    public void testUsuarioConPunto() {
        // Punto debería ser permitido
        assertTrue(usuarioService.registrarUsuario("user.name", "test@email.com", "Password123!"));
    }

    @Test
    public void testPasswordConDiferentesCaracteresEspeciales() {
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario", "test@email.com", "P@ssw0rd#123"));
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario2", "test2@email.com", "P$ssw0rd%123"));
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario3", "test3@email.com", "P&ssw0rd*123"));
    }

    @Test
    public void testCorreoConSubdominio() {
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario", "test@sub.dominio.com", "Password123!"));
    }

    @Test
    public void testCorreoConGuion() {
        assertTrue(usuarioService.registrarUsuario("nuevoUsuario", "test-user@domain.com", "Password123!"));
    }
}
