package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Usuario;
import vistas.VistaListadehashtags;

public class Lista_de_Hashtags extends VistaListadehashtags{
	public Acceder_a_Hashtag _accederaHashtag;
	public Vector<Lista_de_Hashtags_item> _item = new Vector<Lista_de_Hashtags_item>();
	
	public Lista_de_Hashtags(Acceder_a_Hashtag accederaHashtag) {
		this._accederaHashtag = accederaHashtag;
		
		basededatos.Hashtag[] hashtags = Usuario.iUsuarioNoRegistrado.cargarHashtags();
		for (int i = 0; i < hashtags.length; i++) {
			Lista_de_Hashtags_item item = new Lista_de_Hashtags_item(this, hashtags[i]);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
	}
	
}