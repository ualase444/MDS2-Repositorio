package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Lista_de_tweets_Usuario_No_Registrado extends Lista_de_tweets_comun {
	public Lista_de_tweets _listadetweets;
	public Vector<Lista_de_tweets_Usuario_No_Registrado_item> _item = new Vector<Lista_de_tweets_Usuario_No_Registrado_item>();
	
	public Lista_de_tweets_Usuario_No_Registrado(Lista_de_tweets listadetweets) {
		this._listadetweets = listadetweets;
		Lista_de_tweets_Usuario_No_Registrado_item l1 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l2 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l3 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l4 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l5 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l6 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l7 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		Lista_de_tweets_Usuario_No_Registrado_item l8 = new Lista_de_tweets_Usuario_No_Registrado_item(this, null);
		
		this.getContenido().as(VerticalLayout.class).add(l1);
		this.getContenido().as(VerticalLayout.class).add(l2);
		this.getContenido().as(VerticalLayout.class).add(l3);
		this.getContenido().as(VerticalLayout.class).add(l4);
		this.getContenido().as(VerticalLayout.class).add(l5);
		this.getContenido().as(VerticalLayout.class).add(l6);
		this.getContenido().as(VerticalLayout.class).add(l7);
		this.getContenido().as(VerticalLayout.class).add(l8);
	}
	
}