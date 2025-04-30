package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Lista_de_tweets_Administrador extends Lista_de_tweets_comun {
	public Lista_de_tweets _listadetweets;
	public Vector<Lista_de_tweets_Administrador_item> _item = new Vector<Lista_de_tweets_Administrador_item>();
	
	public Lista_de_tweets_Administrador(Lista_de_tweets listadetweets) {
		this._listadetweets = listadetweets;
		
		Lista_de_tweets_Administrador_item l1 = new Lista_de_tweets_Administrador_item(this, null);
		Lista_de_tweets_Administrador_item l2 = new Lista_de_tweets_Administrador_item(this, null);
		Lista_de_tweets_Administrador_item l3 = new Lista_de_tweets_Administrador_item(this, null);
		Lista_de_tweets_Administrador_item l4 = new Lista_de_tweets_Administrador_item(this, null);
		
		this.getContenido().as(VerticalLayout.class).add(l1);
		this.getContenido().as(VerticalLayout.class).add(l2);
		this.getContenido().as(VerticalLayout.class).add(l3);
		this.getContenido().as(VerticalLayout.class).add(l4);
	}
	
}