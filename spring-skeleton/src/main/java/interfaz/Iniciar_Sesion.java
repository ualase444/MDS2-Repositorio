package interfaz;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;
import vistas.VistaIniciarsesion;

public class Iniciar_Sesion extends VistaIniciarsesion{
//	private Label _iniciarSesion;
//	private TextField _nombreUsuario;
//	private TextField _contrasena;
//	private Button _contrasenaOlvidada;
//	private Button _acceder;
//	private Label _o;
//	private Button _registrarse;
//	private Button _cancelar;
//	private Button _registroGoogleB;
//	private Label _recordarcontrase�a;
//	private Button _recordarContrase�aB;
//	private Label _preguntaCuenta;
	public API_Google _aPIGoogle;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;
	public Lista_de_tweets_Usuario_No_Registrado_item _listadetweetsUsuarioNoRegistrado;
	public Ver_tweet_Usuario_No_Registrado _vertweetUsuarioNoRegistrado;
	public Lista_de_comentarios_Usuario_No_Registrado_item _listadecomentariosUsuarioNoRegistrado;
	public Ver_perfil_de_Usuario_Usuario_No_Registrado _verperfildeUsuarioUsuarioNoRegistrado;
	public Recuperar_contrasena _recuperarcontrasena;
	public Registrarse _registrarse;
	public Iniciar_Sesion_Google _iniciarSesionGoogle;
	
	public Iniciar_Sesion(Encabezado_Usuario_No_Registrado encabezadoUsuarioNoRegistrado) {
		this._encabezadoUsuarioNoRegistrado = encabezadoUsuarioNoRegistrado;
		inicializar();
	}
	
	public Iniciar_Sesion(Lista_de_tweets_Usuario_No_Registrado_item listadetweetsUsuarioNoRegistrado) {
		this._listadetweetsUsuarioNoRegistrado = listadetweetsUsuarioNoRegistrado;
		inicializar();
	}
	
	public Iniciar_Sesion(Ver_tweet_Usuario_No_Registrado vertweetUsuarioNoRegistrado) {
		this._vertweetUsuarioNoRegistrado = vertweetUsuarioNoRegistrado;
		inicializar();
	}
	
	public Iniciar_Sesion(Lista_de_comentarios_Usuario_No_Registrado_item listadecomentariosUsuarioNoRegistrado) {
		this._listadecomentariosUsuarioNoRegistrado = listadecomentariosUsuarioNoRegistrado;
		inicializar();
	}
	
	public Iniciar_Sesion(Ver_perfil_de_Usuario_Usuario_No_Registrado verperfildeUsuarioUsuarioNoRegistrado) {
		this._verperfildeUsuarioUsuarioNoRegistrado = verperfildeUsuarioUsuarioNoRegistrado;
		inicializar();
	}
	
	private void inicializar() {
		this.getMensajeError_LY().setVisible(false);
		//En esta línea iría código CheckBox Recordar contraseña
		this.getContrasenaOlvidadaBT().addClickListener(event -> Recuperarcontrasena());
		this.getAccederBT().addClickListener(event -> ValidacionInicioSesion());
		this.getInicioSesionGoogleBT().addClickListener(event -> IniciarSesionGoogle());
		this.getRegistrateBT().addClickListener(event -> Registrarse());
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
	}
	
	public void Recuperarcontrasena() {
		this._recuperarcontrasena = new Recuperar_contrasena(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._recuperarcontrasena);
	}

	public void ValidacionInicioSesion() {
		this.getMensajeError_LY().setVisible(false);
		/*
		 * Hay que verificar si las credenciales son correctas en la base de datos
		 * y posteriormente actualizar el valor de static Usuario
		 */
		Usuario.user = Usuario.iUsuarioNoRegistrado.login(this.getNombreUsuarioTF().getValue(), this.getContrasenaPF().getValue());
		Usuario.admin = Usuario.iUsuarioNoRegistrado.loginAdmin(this.getNombreUsuarioTF().getValue(), this.getContrasenaPF().getValue());
		if(Usuario.user == null && Usuario.admin == null) {
			this.getMensajeError_LY().setVisible(true);
		} else {
			Pantalla.MainView.removeAll();
			if (Usuario.user != null) {
				Usuario.tipoUsuario = TipoUsuario.REGISTRADO;
				Usuario_Registrado inicioRegistrado = new Usuario_Registrado((MainView) Pantalla.MainView);				
				Pantalla.MainView.add(inicioRegistrado);
			} else {
				Usuario.tipoUsuario = TipoUsuario.ADMIN;
				Administrador inicioAdministrador = new Administrador((MainView) Pantalla.MainView);
				Pantalla.MainView.add(inicioAdministrador);
			}
			Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
			if (this.getRecordarContrasenaCheckBox().getValue()) {
				String rutaProyecto = System.getProperty("user.dir");
		        String rutaArchivo = Paths.get(rutaProyecto, "/src/main/resources/sesion.txt").toString();
		        try (FileWriter escritor = new FileWriter(rutaArchivo)) {
		            escritor.write("1\n" + this.getNombreUsuarioTF().getValue() + "\n" + this.getContrasenaPF().getValue());
		        } catch (IOException e) {
		            System.out.println("Error al escribir en el archivo: " + e.getMessage());
		        }
			}
		}
	}

	public void Registrarse() {
		this._registrarse = new Registrarse(this);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._registrarse);
	}

	public void IniciarSesionGoogle() {
		throw new UnsupportedOperationException();
	}
}