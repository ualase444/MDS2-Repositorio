package interfaz;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Usuario;

public class Mural_de_tweets_Administrador extends Lista_de_tweets_Administrador {

	public Administrador _administrador;
	public Vector<Mural_de_tweets_Administrador_item> _item = new Vector<Mural_de_tweets_Administrador_item>();
	
	public Mural_de_tweets_Administrador(Lista_de_tweets listadetweets, Administrador administrador) {
		super(listadetweets);
		this._administrador = administrador;
		
		basededatos.Tweet[] tweets = Usuario.iAdministrador.cargarTweets();
		Arrays.sort(tweets, Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
		for (int i = 0; i < tweets.length; i++) {
			Mural_de_tweets_Administrador_item item = new Mural_de_tweets_Administrador_item(this, tweets[i]);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
	}
	
}