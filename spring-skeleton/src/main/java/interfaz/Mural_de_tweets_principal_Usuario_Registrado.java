package interfaz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Usuario;

public class Mural_de_tweets_principal_Usuario_Registrado extends Lista_de_tweets_Usuario_Registrado {
	
	public Usuario_Registrado _usuarioRegistrado;
	public Vector<Mural_de_tweets_principal_Usuario_Registrado_item> _item = new Vector<Mural_de_tweets_principal_Usuario_Registrado_item>();

	public Mural_de_tweets_principal_Usuario_Registrado(Lista_de_tweets listadetweets, Usuario_Registrado usuarioRegistrado) {
		super(listadetweets);
		this._usuarioRegistrado = usuarioRegistrado;
		
		basededatos.Usuario_Registrado[] usuarios = Usuario.user.getSeguidosUsuario_registrados();
		ArrayList<basededatos.Tweet> tweets = new ArrayList<>();
		for (int i = 0; i < usuarios.length; i++) {
			basededatos.Tweet[] tweetsAux = usuarios[i].tweets.toArray();
			for (int j = 0; j < tweetsAux.length; j++) {
				tweets.add(tweetsAux[j]);
			}
		}
		
		tweets.addAll(Arrays.asList(Usuario.user.tweets.toArray()));
		tweets.sort(Comparator.comparing(basededatos.Tweet::getFechaPublicacion).reversed());
		
		for (basededatos.Tweet t : tweets) {
			Mural_de_tweets_principal_Usuario_Registrado_item item = new Mural_de_tweets_principal_Usuario_Registrado_item(this, t);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
		
	}
	
}