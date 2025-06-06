package interfaz;

import com.vaadin.flow.component.dialog.Dialog;

public class Retweet_Ver_tweet extends Retweet_comun {
	public Ver_tweet_Usuario_Registrado _vertweetUsuarioRegistrado;
	
	public Retweet_Ver_tweet(Ver_tweet_Usuario_Registrado vertweetUsuarioRegistrado, Dialog popUp, basededatos.Tweet t) {
		super(popUp, t);
		this._vertweetUsuarioRegistrado = vertweetUsuarioRegistrado;
	}
}