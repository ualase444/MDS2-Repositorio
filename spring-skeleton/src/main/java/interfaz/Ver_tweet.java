package interfaz;

import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Ver_tweet {
	public Lista_de_tweets_comun_item _listadetweetscomun;
	public Ver_tweet_Usuario_No_Registrado _vertweetUsuarioNoRegistrado;
	public Ver_tweet_Usuario_Registrado _vertweetUsuarioRegistrado;
	public Ver_tweet_Administrador _vertweetAdministrador;

	public Ver_tweet(Lista_de_tweets_comun_item listadetweetscomun) {
		this._listadetweetscomun = listadetweetscomun;
	}
	
	public Ver_tweet_comun redirigir_Ver_Tweet() {
		if(Usuario.tipoUsuario == TipoUsuario.ADMIN) {
			return VertweetAdministrador();
		} else if(Usuario.tipoUsuario == TipoUsuario.REGISTRADO) {
			return VertweetUsuarioRegistrado();
		} else
			return VertweetUsuarioNoRegistrado();
	}
	
	public Ver_tweet_comun VertweetUsuarioNoRegistrado() {
		this._vertweetUsuarioNoRegistrado = new Ver_tweet_Usuario_No_Registrado(this, this._listadetweetscomun.t);
		return this._vertweetUsuarioNoRegistrado;
	}

	public Ver_tweet_comun VertweetUsuarioRegistrado() {
		this._vertweetUsuarioRegistrado = new Ver_tweet_Usuario_Registrado(this, this._listadetweetscomun.t);
		return this._vertweetUsuarioRegistrado;
	}

	public Ver_tweet_comun VertweetAdministrador() {
		this._vertweetAdministrador = new Ver_tweet_Administrador(this, this._listadetweetscomun.t);
		return this._vertweetAdministrador;
	}
}