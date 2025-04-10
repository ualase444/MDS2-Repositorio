package interfaz;

import vistas.VistaRecuperarcontrasena;

public class Recuperar_contrasena extends VistaRecuperarcontrasena{
//	private Label _cambioDeContrasena;
//	private TextField _contrasena;
//	private Button _salir;
//	private Button _enviarLink;
	public Iniciar_Sesion _iniciarSesion;
	public Codigo_de_verificacion _codigodeverificacion;

	public Recuperar_contrasena(Iniciar_Sesion iniciarSesion) {
		this._iniciarSesion = iniciarSesion;
	}
	
	public void Codigodeverificacion() {
		throw new UnsupportedOperationException();
	}

	public void ValidacionCorreoenBBDD() {
		throw new UnsupportedOperationException();
	}
}