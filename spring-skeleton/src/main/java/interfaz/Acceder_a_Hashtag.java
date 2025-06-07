package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import basededatos.Hashtag;
import vistas.VistaAccederahashtag;

public class Acceder_a_Hashtag extends VistaAccederahashtag{
//	private Label _nombreHashtag;
//	private Label _listadoDeHashtags;
	public Lista_de_Hashtags _listadeHashtags;
	public Lista_de_tweets _listadetweets;
	public Encabezado _encabezado;
	
	Hashtag h;
	public Acceder_a_Hashtag(Hashtag h) {
		this.h = h;
		this.getNombreHashtag_h2().setText("#" + this.h.getHashtag());
		Encabezado();
		Listadetweets();
		ListadeHashtags();
	}
	
	public void ListadeHashtags() {
		this._listadeHashtags = new Lista_de_Hashtags(this);
		this.getListaHashtagsContent().as(VerticalLayout.class).add(this._listadeHashtags);
	}

	public void Listadetweets() {
		this._listadetweets = new Lista_de_tweets(this);
		this.getListaTweetsContent().as(VerticalLayout.class).add(this._listadetweets.redirigir_Lista_Tweets(null, 3, this.h));
	}

	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}