package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;

public class Lista_de_tweets {
	public Acceder_a_Hashtag _accederaHashtag;
	public Ver_perfil_de_Usuario_NR_RE_Admin_comun _verperfildeUsuarioNRREAdmincomun;
	public Lista_de_tweets_Usuario_No_Registrado _listadetweetsUsuarioNoRegistrado;
	public Lista_de_tweets_Usuario_Registrado _listadetweetsUsuarioRegistrado;
	public Lista_de_tweets_Administrador _listadetweetsAdministrador;
	
	public Lista_de_tweets(Acceder_a_Hashtag accederaHashtag) {
		this._accederaHashtag = accederaHashtag;
	}
	
	public Lista_de_tweets(Ver_perfil_de_Usuario_NR_RE_Admin_comun verperfildeUsuarioNRREAdmincomun) {
		this._verperfildeUsuarioNRREAdmincomun = verperfildeUsuarioNRREAdmincomun;
	}
	
	public Lista_de_tweets_comun redirigir_Lista_Tweets() {
		if(Pantalla.tipoUsuario == TipoUsuario.REGISTRADO) {
			return ListadetweetsUsuarioRegistrado();
		} else if(Pantalla.tipoUsuario == TipoUsuario.ADMIN) {
			return ListadetweetsAdministrador();
		} else
			return ListadetweetsUsuarioNoRegistrado();
	}
	
	public Lista_de_tweets_comun ListadetweetsUsuarioNoRegistrado() {
		this._listadetweetsUsuarioNoRegistrado = new Lista_de_tweets_Usuario_No_Registrado(this);
		return this._listadetweetsUsuarioNoRegistrado;
	}

	public Lista_de_tweets_comun ListadetweetsUsuarioRegistrado() {
		this._listadetweetsUsuarioRegistrado = new Lista_de_tweets_Usuario_Registrado(this);
		return this._listadetweetsUsuarioRegistrado;
	}

	public Lista_de_tweets_comun ListadetweetsAdministrador() {
		this._listadetweetsAdministrador = new Lista_de_tweets_Administrador(this);
		return this._listadetweetsAdministrador;
	}
}