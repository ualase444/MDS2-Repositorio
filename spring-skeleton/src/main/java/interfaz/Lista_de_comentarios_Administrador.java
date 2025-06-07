package interfaz;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.Tweet;
import twitter.MainView.Usuario;

public class Lista_de_comentarios_Administrador extends Lista_de_comentarios_comun {
	public Lista_de_comentarios _listadecomentarios;
	public Vector<Lista_de_comentarios_Administrador_item> _item = new Vector<Lista_de_comentarios_Administrador_item>();
	
	public Lista_de_comentarios_Administrador(Lista_de_comentarios listadecomentarios, basededatos.Tweet t) {
		super(t);
		this._listadecomentarios = listadecomentarios;
		
		basededatos.Comentario[] comentarios = t.tiene.toArray();
		Arrays.sort(comentarios, Comparator.comparing(basededatos.Comentario::getFechaPublicacion));
		for (int i = 0; i < comentarios.length; i++) {
			Lista_de_comentarios_Administrador_item item = new Lista_de_comentarios_Administrador_item(this, comentarios[i]);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
	}
	
}