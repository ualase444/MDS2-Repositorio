package interfaz;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Encabezado_Admin_Registrado_comun extends Encabezado_comun {
//	private Button _cerrarSesion;

	public Encabezado_Admin_Registrado_comun() {
		this.getInicioUNoR_BT().setVisible(false);
		this.getIniciarSesionBT().setVisible(false);
		this.getRegistrarseBT().setVisible(false);
		this.getCerrarSesionBT().addClickListener(event -> CerrarSesion());
	}
	
	public void CerrarSesion() {
		Usuario.user = null;
		Usuario.admin = null;
		Usuario.tipoUsuario = TipoUsuario.NO_REGISTRADO;
		String rutaProyecto = System.getProperty("user.dir");
        String rutaArchivo = Paths.get(rutaProyecto, "/src/main/resources/sesion.txt").toString();
		try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.write("0\n"); // Sobrescribe el archivo con "0"
            System.out.println("Sesión cerrada correctamente.");
        } catch (IOException e) {
            System.out.println("Error al borrar los datos de sesión: " + e.getMessage());
        }
		Usuario_No_Registrado inicioNoRegistrado = new Usuario_No_Registrado();
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(inicioNoRegistrado);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
	}
}