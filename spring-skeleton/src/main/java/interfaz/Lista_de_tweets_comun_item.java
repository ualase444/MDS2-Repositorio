package interfaz;

import vistas.VistaListadetweetscomun_item;

public class Lista_de_tweets_comun_item extends VistaListadetweetscomun_item{
//	private Button _nick;
//	private Label _fechaDePublicacion;
//	private Image _fotoDePerfil;
//	private Label _contenidoTweet;
//	private Button _comentariosB;
//	private Label _numComentarios;
//	private Label _numMegusta;
//	private Label _numRetweets;
	public Lista_de_tweets_comun _listadetweetscomun;
	public Ver_tweet _vertweet;
	public Ver_perfil_de_Usuario _verperfildeUsuario;

	public Lista_de_tweets_comun_item(Lista_de_tweets_comun listadetweetscomun) {
		this._listadetweetscomun = listadetweetscomun;
	}
	
	public void Vertweet() {
		throw new UnsupportedOperationException();
	}

	public void VerperfildeUsuario() {
		throw new UnsupportedOperationException();
	}
}