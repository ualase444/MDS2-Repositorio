package interfaz;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.Retweet;
import basededatos.Tweet;
import twitter.MainView.Usuario;
import vistas.VistaListaderetweets;

public class Lista_de_retweets extends VistaListaderetweets{
	public Lista_de_notificaciones _listadenotificaciones;
	public Vector<Lista_de_retweets_item> _item = new Vector<Lista_de_retweets_item>();
	
	public Lista_de_retweets(Lista_de_notificaciones listadenotificaciones) {
		this._listadenotificaciones = listadenotificaciones;
		
		Tweet[] tweets = Usuario.user.tweets.toArray();
		for (int i = 0; i < tweets.length; i++) {
			Retweet[] rt = tweets[i].retweets.toArray();
			Arrays.sort(rt, Comparator.comparing(Retweet::getFechaPublicacion));
			for (int j = 0; j < rt.length; j++) {
				basededatos.Usuario_Registrado usuarioQueHaceRT = rt[i].getUsuario_Registrado();
				Lista_de_retweets_item item = new Lista_de_retweets_item(this, usuarioQueHaceRT);
				this.getContenido().as(VerticalLayout.class).add(item);	
			}
		}
	}
	
}