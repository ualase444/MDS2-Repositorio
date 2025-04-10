package interfaz;

import com.vaadin.flow.component.Component;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import vistas.VistaEncabezado;

public class Encabezado extends VistaEncabezado{
	public Acceder_a_Hashtag _accederaHashtag;
	public Ver_tweet_comun _vertweetcomun;
	public Ver_perfil_de_Usuario_comun _verperfildeUsuariocomun;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;

	public Encabezado(Acceder_a_Hashtag accederaHashtag) {
		this._accederaHashtag = accederaHashtag;
	}
	
	public Encabezado(Ver_tweet_comun vertweetcomun) {
		this._vertweetcomun = vertweetcomun;
	}
	
	public Encabezado(Ver_perfil_de_Usuario_comun verperfildeUsuariocomun) {
		this._verperfildeUsuariocomun = verperfildeUsuariocomun;
	}
	
	public Component redirigirEncabezado() {
		if (Pantalla.tipoUsuario == TipoUsuario.NO_REGISTRADO) {
			return EncabezadoUsuarioNoRegistrado();
		} else {
			return EncabezadoAdminRegistrado();
		}
	}
	
	public Component EncabezadoUsuarioNoRegistrado() {
		this._encabezadoUsuarioNoRegistrado = new Encabezado_Usuario_No_Registrado(this);
		return this._encabezadoUsuarioNoRegistrado;
	}

	public Component EncabezadoAdminRegistrado() {
		this._encabezadoAdminRegistrado = new Encabezado_Admin_Registrado(this);
		return this._encabezadoAdminRegistrado.redirigirEncabezado();
	}
}