package interfaz;

import vistas.VistaUsuarioregistrado;
import twitter.MainView;
//import basededatos.iUsuarioRegistrado;

public class Usuario_Registrado extends VistaUsuarioregistrado{
//	private Button _listadoDeUsuarios;
//	private Button _listadoDeHahtags;
//	private Button _publicarTweet;
//	private Label _publicarTweetL;
//	private Label _muralTweets;
//	public iUsuarioRegistrado _iUsuarioRegistrado;
	public Mural_de_tweets_principal_Usuario_Registrado _muraldetweetsprincipalUsuarioRegistrado;
	public Lista_HG_US _listaHGUS;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;
	public Publicar_un_tweet _publicaruntweet;

	MainView MainView;
	public Usuario_Registrado(MainView MainView){
		this.MainView = MainView;
	}
	
	public void MuraldetweetsprincipalUsuarioRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void ListaHGUS() {
		throw new UnsupportedOperationException();
	}

	public void ListadodeHashtag() {
		throw new UnsupportedOperationException();
	}

	public void Listadodeusuarios() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoUsuarioRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void Publicaruntweet() {
		throw new UnsupportedOperationException();
	}
}