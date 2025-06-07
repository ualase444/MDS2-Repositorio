package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Lista_de_tweets_Usuario_Registrado extends Lista_de_tweets_comun {
	public Lista_de_tweets _listadetweets;
	public Vector<Lista_de_tweets_Usuario_Registrado_item> _item = new Vector<Lista_de_tweets_Usuario_Registrado_item>();
	
	public Lista_de_tweets_Usuario_Registrado(Lista_de_tweets listadetweets) {
		this._listadetweets = listadetweets;
	}
	
}