package interfaz;

import java.util.Vector;

import vistas.VistaListaderetweets;

public class Lista_de_retweets extends VistaListaderetweets{
	public Lista_de_notificaciones _listadenotificaciones;
	public Vector<Lista_de_retweets_item> _item = new Vector<Lista_de_retweets_item>();
	
	public Lista_de_retweets(Lista_de_notificaciones listadenotificaciones) {
		this._listadenotificaciones = listadenotificaciones;
	}
	
}