/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import Models.Usuario;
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
public class JUnitModels {
    
    public JUnitModels() {
    }
    
    @Test
    public void testConstructorVacio() {
        Usuario usuario = new Usuario();
        assertNotNull(usuario);
        assertNull(usuario.getUsuario());
        assertNull(usuario.getCorreo());
        assertNull(usuario.getContrasena());
    }
    
    @Test
    public void testConstructorConParametros() {
        Usuario usuario = new Usuario("testUser", "test@email.com", "Password123!");
        
        assertEquals("testUser", usuario.getUsuario());
        assertEquals("test@email.com", usuario.getCorreo());
        assertEquals("Password123!", usuario.getContrasena());
    }
    
    @Test
    public void testGettersYSetters() {
        Usuario usuario = new Usuario();
        
        usuario.setUsuario("nuevoUsuario");
        usuario.setCorreo("nuevo@email.com");
        usuario.setContrasena("NuevaPass123!");
        
        assertEquals("nuevoUsuario", usuario.getUsuario());
        assertEquals("nuevo@email.com", usuario.getCorreo());
        assertEquals("NuevaPass123!", usuario.getContrasena());
    }
    
    @Test
    public void testSetterConNull() {
        Usuario usuario = new Usuario("user", "email", "pass");
        
        usuario.setUsuario(null);
        usuario.setCorreo(null);
        usuario.setContrasena(null);
        
        assertNull(usuario.getUsuario());
        assertNull(usuario.getCorreo());
        assertNull(usuario.getContrasena());
    }
}
