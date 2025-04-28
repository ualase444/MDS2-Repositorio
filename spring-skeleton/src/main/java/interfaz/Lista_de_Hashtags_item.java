package interfaz;

import vistas.VistaListadehashtags_item;
import diagrama_bd.Hashtag;

public class Lista_de_Hashtags_item extends VistaListadehashtags_item{
//	private Button _hashtag;
	public Lista_de_Hashtags _listadeHashtags;
	
	Hashtag h;
	public Lista_de_Hashtags_item(Lista_de_Hashtags listadeHashtags, Hashtag h) {
		this._listadeHashtags = listadeHashtags;
		this.h = h;
	}
	
	public void Hashtag() {
		throw new UnsupportedOperationException();
	}
}