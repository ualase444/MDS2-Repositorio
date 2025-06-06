package interfaz;

import com.vaadin.flow.component.dialog.Dialog;

public class Retweet_Lista_de_tweets extends Retweet_comun {
	public Lista_de_tweets_Usuario_Registrado_item _listadetweetsUsuarioRegistrado;
	
	public Retweet_Lista_de_tweets(Lista_de_tweets_Usuario_Registrado_item listadetweetsUsuarioRegistrado, Dialog popUp, basededatos.Tweet t) {
		super(popUp, t);
		this._listadetweetsUsuarioRegistrado = listadetweetsUsuarioRegistrado;
	}
}