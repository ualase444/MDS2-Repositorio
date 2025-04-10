package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaAccederahashtag;

public class Acceder_a_Hashtag extends VistaAccederahashtag{
//	private Label _nombreHashtag;
//	private Label _listadoDeHashtags;
	public Lista_de_Hashtags _listadeHashtags;
	public Lista_de_tweets _listadetweets;
	public Encabezado _encabezado;
	
	public Acceder_a_Hashtag() {
		Encabezado();
		Listadetweets();
		ListadeHashtags();
	}
	
	public void ListadeHashtags() {
		throw new UnsupportedOperationException();
	}

	public void Listadetweets() {
		throw new UnsupportedOperationException();
	}

	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}