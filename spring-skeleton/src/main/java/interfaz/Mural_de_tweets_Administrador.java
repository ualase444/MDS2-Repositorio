package interfaz;

import java.util.Vector;

public class Mural_de_tweets_Administrador extends Lista_de_tweets_Administrador {

	public Administrador _administrador;
	public Vector<Mural_de_tweets_Administrador_item> _item = new Vector<Mural_de_tweets_Administrador_item>();
	
	public Mural_de_tweets_Administrador(Lista_de_tweets listadetweets, Administrador administrador) {
		super(listadetweets);
		this._administrador = administrador;
	}
	
}