package interfaz;

import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Lista_de_comentarios {
	public Ver_tweet_comun _vertweetcomun;
	public Lista_de_comentarios_Usuario_No_Registrado _listadecomentariosUsuarioNoRegistrado;
	public Lista_de_comentarios_Usuario_Registrado _listadecomentariosUsuarioRegistrado;
	public Lista_de_comentarios_Administrador _listadecomentariosAdministrador;

	basededatos.Tweet t;
	public Lista_de_comentarios(Ver_tweet_comun vertweetcomun, basededatos.Tweet t) {
		this.t = t;
		this._vertweetcomun = vertweetcomun;
	}
	
	public Lista_de_comentarios_comun redirigir_Lista_Comentarios() {
		if (Usuario.tipoUsuario == TipoUsuario.REGISTRADO) {
			return ListadecomentariosUsuarioRegistrado();
		} else if (Usuario.tipoUsuario == TipoUsuario.ADMIN) {
			return ListadecomentariosAdministrador();
		} else
			return ListadecomentariosUsuarioNoRegistrado();
	}
	
	public Lista_de_comentarios_comun ListadecomentariosUsuarioNoRegistrado() {
		this._listadecomentariosUsuarioNoRegistrado = new Lista_de_comentarios_Usuario_No_Registrado(this, this.t);
		return this._listadecomentariosUsuarioNoRegistrado;
	}

	public Lista_de_comentarios_comun ListadecomentariosUsuarioRegistrado() {
		this._listadecomentariosUsuarioRegistrado = new Lista_de_comentarios_Usuario_Registrado(this, this.t);
		return this._listadecomentariosUsuarioRegistrado;
	}

	public Lista_de_comentarios_comun ListadecomentariosAdministrador() {
		this._listadecomentariosAdministrador = new Lista_de_comentarios_Administrador(this, this.t);
		return this._listadecomentariosAdministrador;
	}
}