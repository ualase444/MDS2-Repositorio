package twitter;

import org.springframework.beans.factory.annotation.Autowired;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;

import basededatos.*;

import interfaz.Administrador;
import interfaz.Usuario_No_Registrado;
import interfaz.Usuario_Registrado;

/**
 * A sample Vaadin view class.
 * <p>
 * To implement a Vaadin view just extend any Vaadin component and use @Route
 * annotation to announce it in a URL as a Spring managed bean.
 * <p>
 * A new instance of this class is created for every new user and every browser
 * tab/window.
 * <p>
 * The main view contains a text field for getting the user name and a button
 * that shows a greeting message in a notification.
 */
@Route
@CssImport("./styles/shared-styles.css")
@CssImport(value = "./styles/vaadin-text-field-styles.css", themeFor = "vaadin-text-field")
public class MainView extends VerticalLayout {

    /**
     * Construct a new Vaadin view.
     * <p>
     * Build the initial UI state for the user accessing the application.
     *
     * @param service
     *            The message service. Automatically injected Spring managed
     *            bean.
     */
	
	public enum TipoUsuario{
		NO_REGISTRADO,
		REGISTRADO,
		ADMIN
	}
	
	public static class Pantalla{
		public static VerticalLayout MainView;
		public static Component Anterior;
	}
	
	public static class Usuario{
		public static basededatos.Usuario_Registrado user;
		public static basededatos.Administrador admin;
		public static TipoUsuario tipoUsuario = TipoUsuario.NO_REGISTRADO;
		public static iAdministrador iAdministrador = new BDPrincipal();
		public static iUsuarioRegistrado iUsuarioRegistrado = new BDPrincipal();
		public static iUsuarioNoRegistrado iUsuarioNoRegistrado = new BDPrincipal();
	}
	
	private static class Credenciales {
	    public static String usuario;
	    public static String password;
	}
	
	private static boolean leerCredenciales() {
		String rutaProyecto = System.getProperty("user.dir");
        String rutaArchivo = Paths.get(rutaProyecto, "/src/main/resources/sesion.txt").toString();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String primeraLinea = br.readLine(); // Leer 0 o 1
            if (primeraLinea == null || !primeraLinea.equals("1")) {
                System.out.println("No hay datos que cargar.");
                return false;
            }

            String usuario = br.readLine(); // Leer usuario
            String password = br.readLine(); // Leer contraseña
            
            if (usuario != null && password != null) {
                Credenciales.usuario = usuario;
                Credenciales.password = password;
                return true;
            } else {
                System.out.println("Formato de archivo incorrecto.");
                return false;
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return false;
        }
    }
	
	private boolean inicioSesion() {
		if (!leerCredenciales()) {
			return false;
		}
		Usuario.user = Usuario.iUsuarioNoRegistrado.login(Credenciales.usuario, Credenciales.password);
		Usuario.admin = Usuario.iUsuarioNoRegistrado.loginAdmin(Credenciales.usuario, Credenciales.password);
		if (Usuario.user != null) {
			Usuario.tipoUsuario = TipoUsuario.REGISTRADO;
			Usuario_Registrado inicioRegistrado = new Usuario_Registrado(this);	
			add(inicioRegistrado);
		} else if (Usuario.admin != null){
			Usuario.tipoUsuario = TipoUsuario.ADMIN;
			Administrador inicioAdministrador = new Administrador(this);
			add(inicioAdministrador);
		} else {
			return false;
		}
		return true;
	}
	
    public MainView(@Autowired GreetService service) {
        if (!inicioSesion()) {
        	Usuario_No_Registrado inicioNoRegistrado = new Usuario_No_Registrado(this);
        	add(inicioNoRegistrado);
		}
        Pantalla.MainView = this;
    }

}