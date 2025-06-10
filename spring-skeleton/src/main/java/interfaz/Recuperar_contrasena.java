package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;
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
		this.getMensajeError_Layout().setVisible(false);
		this.getSalirBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
		this.getEnviarLinkBT().addClickListener(event -> ValidacionCorreoenBBDD());
	}
	
	public void Codigodeverificacion(basededatos.Usuario_Registrado usuario) {
		this._codigodeverificacion = new Codigo_de_verificacion(this, usuario);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._codigodeverificacion);
	}

	public void ValidacionCorreoenBBDD() {
		this.getMensajeError_Layout().setVisible(false);
		basededatos.Usuario_Registrado usuario = Usuario.iUsuarioNoRegistrado.validacionCorreo(this.getEmailTF().getValue());
		if (usuario != null) {
			Codigodeverificacion(usuario);
		} else {
			this.getMensajeError_Layout().setVisible(true);
		}
	}
}