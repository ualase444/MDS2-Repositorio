package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaRegistrarse;

public class Registrarse extends VistaRegistrarse{
//	private Label _registrarse;
//	private TextField _nick;
//	private TextField _descripcion;
//	private TextField _imagenDeFondo;
//	private TextField _fotoDePerfil;
//	private TextField _correoElectronico;
//	private TextField _contrasena;
//	private TextField _repetirContrasena;
//	private Image _fotoDePerfilP;
//	private Image _imagenDeFondoP;
//	private Button _cancelar;
//	private Button _registrarseB;
//	private Label _fotoDePerfilPL;
//	private Label _imagenDeFondoPL;
	public Iniciar_Sesion _iniciarSesion;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;
	public Codigo_de_verificacion_Registro _codigodeverificacionRegistro;

	public Registrarse(Iniciar_Sesion iniciarSesion) {
		this._iniciarSesion = iniciarSesion;
		inicializar();
	}
	
	public Registrarse(Encabezado_Usuario_No_Registrado encabezadoUsuarioNoRegistrado) {
		this._encabezadoUsuarioNoRegistrado = encabezadoUsuarioNoRegistrado;
		inicializar();
	}
	
	private void inicializar() {
		this.getErrorRelleneTodosLosCampos_LY().setVisible(false);
		this.getErrorFormatoContrasena_LY().setVisible(false);
		this.getErrorLasContrasenasNoCoinciden_LY().setVisible(false);
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		//En esta línea iría el código del BT Registrarse (ValidacionRegistro())
	}
	
	public void CodigodeverificacionRegistro() {
		throw new UnsupportedOperationException();
	}

	public void ValidacionRegistro() {
		throw new UnsupportedOperationException();
	}
}