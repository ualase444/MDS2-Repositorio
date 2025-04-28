package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Mural_de_tweets_principal_Usuario_Registrado extends Lista_de_tweets_Usuario_Registrado {
	
	public Usuario_Registrado _usuarioRegistrado;
	public Vector<Mural_de_tweets_principal_Usuario_Registrado_item> _item = new Vector<Mural_de_tweets_principal_Usuario_Registrado_item>();

	public Mural_de_tweets_principal_Usuario_Registrado(Lista_de_tweets listadetweets, Usuario_Registrado usuarioRegistrado) {
		super(listadetweets);
		this._usuarioRegistrado = usuarioRegistrado;
		
		Mural_de_tweets_principal_Usuario_Registrado_item l1 = new Mural_de_tweets_principal_Usuario_Registrado_item(this, null);
		Mural_de_tweets_principal_Usuario_Registrado_item l2 = new Mural_de_tweets_principal_Usuario_Registrado_item(this, null);
		Mural_de_tweets_principal_Usuario_Registrado_item l3 = new Mural_de_tweets_principal_Usuario_Registrado_item(this, null);
		Mural_de_tweets_principal_Usuario_Registrado_item l4 = new Mural_de_tweets_principal_Usuario_Registrado_item(this, null);
		
		this.getContenido().as(VerticalLayout.class).add(l1);
		this.getContenido().as(VerticalLayout.class).add(l2);
		this.getContenido().as(VerticalLayout.class).add(l3);
		this.getContenido().as(VerticalLayout.class).add(l4);
	}
	
}