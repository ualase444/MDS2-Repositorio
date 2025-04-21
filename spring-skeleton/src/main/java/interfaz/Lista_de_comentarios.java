package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;

public class Lista_de_comentarios {
	public Ver_tweet_comun _vertweetcomun;
	public Lista_de_comentarios_Usuario_No_Registrado _listadecomentariosUsuarioNoRegistrado;
	public Lista_de_comentarios_Usuario_Registrado _listadecomentariosUsuarioRegistrado;
	public Lista_de_comentarios_Administrador _listadecomentariosAdministrador;

	public Lista_de_comentarios(Ver_tweet_comun vertweetcomun) {
		this._vertweetcomun = vertweetcomun;
	}
	
	public Lista_de_comentarios_comun redirigir_Lista_Comentarios() {
		if (Pantalla.tipoUsuario == TipoUsuario.REGISTRADO) {
			return ListadecomentariosUsuarioRegistrado();
		} else if (Pantalla.tipoUsuario == TipoUsuario.ADMIN) {
			return ListadecomentariosAdministrador();
		} else
			return ListadecomentariosUsuarioNoRegistrado();
	}
	
	public Lista_de_comentarios_comun ListadecomentariosUsuarioNoRegistrado() {
		this._listadecomentariosUsuarioNoRegistrado = new Lista_de_comentarios_Usuario_No_Registrado(this);
		return this._listadecomentariosUsuarioNoRegistrado;
	}

	public Lista_de_comentarios_comun ListadecomentariosUsuarioRegistrado() {
		this._listadecomentariosUsuarioRegistrado = new Lista_de_comentarios_Usuario_Registrado(this);
		return this._listadecomentariosUsuarioRegistrado;
	}

	public Lista_de_comentarios_comun ListadecomentariosAdministrador() {
		this._listadecomentariosAdministrador = new Lista_de_comentarios_Administrador(this);
		return this._listadecomentariosAdministrador;
	}
}