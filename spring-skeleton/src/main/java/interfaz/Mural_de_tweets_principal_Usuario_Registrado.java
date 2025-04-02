package interfaz;

import java.util.Vector;

public class Mural_de_tweets_principal_Usuario_Registrado extends Lista_de_tweets_Usuario_Registrado {
	
	public Usuario_Registrado _usuarioRegistrado;
	public Vector<Mural_de_tweets_principal_Usuario_Registrado_item> _item = new Vector<Mural_de_tweets_principal_Usuario_Registrado_item>();

	public Mural_de_tweets_principal_Usuario_Registrado(Lista_de_tweets listadetweets, Usuario_Registrado usuarioRegistrado) {
		super(listadetweets);
		this._usuarioRegistrado = usuarioRegistrado;
	}
}