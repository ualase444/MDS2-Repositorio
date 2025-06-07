package interfaz;

import basededatos.Hashtag;
import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;
import vistas.VistaListadehashtags_item;

public class Lista_de_Hashtags_item extends VistaListadehashtags_item{
//	private Button _hashtag;
	public Lista_de_Hashtags _listadeHashtags;
	
	Hashtag h;
	public Lista_de_Hashtags_item(Lista_de_Hashtags listadeHashtags, Hashtag h) {
		this._listadeHashtags = listadeHashtags;
		this.h = h;
		this.getHashtagBT().setText("#" + this.h.getHashtag());
		this.getHashtagBT().addClickListener(event -> Hashtag());
	}
	
	public void Hashtag() {
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		if (Usuario.tipoUsuario == TipoUsuario.REGISTRADO) {
			Pantalla.MainView.add(new Acceder_a_Hashtag_Usuario_Registrado(null, this.h));
		} else {
			Pantalla.MainView.add(new Acceder_a_Hashtag_Usuario_No_Registrado(null, this.h));
		}	
	}

}