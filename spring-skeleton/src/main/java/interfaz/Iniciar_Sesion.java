package interfaz;

import twitter.MainView;
import twitter.MainView.Pantalla;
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
		//En esta línea iría código CheckBox Recordar contraseña
		this.getContrasenaOlvidadaBT().addClickListener(event -> Recuperarcontrasena());
		//En esta línea iría el código del botón Acceder (ValidacionInicioSesion())
		//En esta línea iría el código del botón IniciarSesionGoogle()
		this.getRegistrateBT().addClickListener(event -> Registrarse());
		this.getCancelarBT().addClickListener(event -> {
        	Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
    		Pantalla.MainView.removeAll();
    		Pantalla.MainView.add(new Usuario_No_Registrado());
		});
	}
	
	public void Recuperarcontrasena() {
		this._recuperarcontrasena = new Recuperar_contrasena(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._recuperarcontrasena);
	}

	public void ValidacionInicioSesion() {
		throw new UnsupportedOperationException();
	}

	public void Registrarse() {
		this._registrarse = new Registrarse(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._registrarse);
	}

	public void IniciarSesionGoogle() {
		throw new UnsupportedOperationException();
	}
}