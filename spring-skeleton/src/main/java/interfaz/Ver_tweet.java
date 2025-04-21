package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;

public class Ver_tweet {
	public Lista_de_tweets_comun_item _listadetweetscomun;
	public Ver_tweet_Usuario_No_Registrado _vertweetUsuarioNoRegistrado;
	public Ver_tweet_Usuario_Registrado _vertweetUsuarioRegistrado;
	public Ver_tweet_Administrador _vertweetAdministrador;

	public Ver_tweet(Lista_de_tweets_comun_item listadetweetscomun) {
		this._listadetweetscomun = listadetweetscomun;
	}
	
	public Ver_tweet_comun redirigir_Ver_Tweet() {
		if(Pantalla.tipoUsuario == TipoUsuario.ADMIN) {
			return VertweetAdministrador();
		} else if(Pantalla.tipoUsuario == TipoUsuario.REGISTRADO) {
			return VertweetUsuarioRegistrado();
		} else
			return VertweetUsuarioNoRegistrado();
	}
	
	public Ver_tweet_comun VertweetUsuarioNoRegistrado() {
		this._vertweetUsuarioNoRegistrado = new Ver_tweet_Usuario_No_Registrado(this);
		return this._vertweetUsuarioNoRegistrado;
	}

	public Ver_tweet_comun VertweetUsuarioRegistrado() {
		this._vertweetUsuarioRegistrado = new Ver_tweet_Usuario_Registrado(this);
		return this._vertweetUsuarioRegistrado;
	}

	public Ver_tweet_comun VertweetAdministrador() {
		this._vertweetAdministrador = new Ver_tweet_Administrador(this);
		return this._vertweetAdministrador;
	}
}