package interfaz;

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
	
	public void ListadetweetsUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void ListadetweetsUsuarioRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void ListadetweetsAdministrador() {
		throw new UnsupportedOperationException();
	}
}