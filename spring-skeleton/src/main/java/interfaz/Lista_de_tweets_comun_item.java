package interfaz;

import twitter.MainView.Pantalla;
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

	public diagrama_bd.Tweet t;
	public Lista_de_tweets_comun_item(Lista_de_tweets_comun listadetweetscomun, diagrama_bd.Tweet t) {
		this._listadetweetscomun = listadetweetscomun;
		this.t = t;
		this.getComentariosBT().addClickListener(event -> Vertweet());
	}
	
	public void Vertweet() {
		this._vertweet = new Ver_tweet(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._vertweet.redirigir_Ver_Tweet());
	}

	public void VerperfildeUsuario() {
		throw new UnsupportedOperationException();
	}
}