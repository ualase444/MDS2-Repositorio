package interfaz;

import vistas.VistaListaderetweets_item;

public class Lista_de_retweets_item extends VistaListaderetweets_item{
//	private Label _notificacionRetweet;
	public Lista_de_retweets _listaderetweets;
	
	basededatos.Usuario_Registrado u;
	public Lista_de_retweets_item(Lista_de_retweets listaderetweets, basededatos.Usuario_Registrado u) {
		this._listaderetweets = listaderetweets;
		this.u = u;
		
		this.getNotificacionRetweetLB().setText("@" + this.u.getNickname() + " ha hecho retweet a uno de tus tweets");
	}
	
}