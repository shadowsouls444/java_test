/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import Controllers.UsuarioController;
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
public class JUnitControllers {
    
    public JUnitControllers() {
    }
    
    private UsuarioController usuarioController;
    
    @Before
    public void setUp() {
        usuarioController = new UsuarioController();
    }
    
    @Test
    public void testConstructor() {
        assertNotNull(usuarioController);
        assertNotNull(usuarioController.usuarioService);
    }
    
    @Test
    public void testRegistroExitoso() {
        // Test con datos válidos
        boolean resultado = usuarioController.registro("nuevoUsuario", "nuevo@correo.com", "Password123!");
        assertTrue("El registro debería ser exitoso con datos válidos", resultado);
    }
    
    @Test
    public void testRegistroFallido() {
        // Test con datos inválidos
        boolean resultado = usuarioController.registro("user", "correo", "pass");
        assertFalse("El registro debería fallar con datos inválidos", resultado);
    }
    
    @Test
    public void testRegistroUsuarioNull() {
        boolean resultado = usuarioController.registro(null, "test@email.com", "Password123!");
        assertFalse(resultado);
    }
    
    @Test
    public void testRegistroCorreoNull() {
        boolean resultado = usuarioController.registro("usuario", null, "Password123!");
        assertFalse(resultado);
    }
    
    @Test
    public void testRegistroPasswordNull() {
        boolean resultado = usuarioController.registro("usuario", "test@email.com", null);
        assertFalse(resultado);
    }
    
    @Test
    public void testRegistroUsuarioCorto() {
        boolean resultado = usuarioController.registro("user", "test@email.com", "Password123!");
        assertFalse(resultado);
    }
    
    @Test
    public void testRegistroCorreoInvalido() {
        boolean resultado = usuarioController.registro("nuevoUsuario", "correoInvalido", "Password123!");
        assertFalse(resultado);
    }
    
    @Test
    public void testRegistroPasswordDebil() {
        boolean resultado = usuarioController.registro("nuevoUsuario", "test@email.com", "pass");
        assertFalse(resultado);
    }
}
