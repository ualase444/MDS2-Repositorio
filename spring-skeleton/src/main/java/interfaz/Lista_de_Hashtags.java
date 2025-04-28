package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaListadehashtags;

public class Lista_de_Hashtags extends VistaListadehashtags{
	public Acceder_a_Hashtag _accederaHashtag;
	public Vector<Lista_de_Hashtags_item> _item = new Vector<Lista_de_Hashtags_item>();
	
	public Lista_de_Hashtags(Acceder_a_Hashtag accederaHashtag) {
		this._accederaHashtag = accederaHashtag;
		Lista_de_Hashtags_item l1 = new Lista_de_Hashtags_item(this, null);
		Lista_de_Hashtags_item l2 = new Lista_de_Hashtags_item(this, null);
		this.getContenido().as(VerticalLayout.class).add(l1);
		this.getContenido().as(VerticalLayout.class).add(l2);
	}

}