package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Usuario;
import vistas.VistaListadehashtagsiniciousuarioregistrado;

public class Lista_de_Hashtags_Inicio_Usuario_Registrado extends VistaListadehashtagsiniciousuarioregistrado{
	public Lista_HG_US _listaHGUS;
	public Vector<Lista_de_Hashtags_Inicio_Usuario_Registrado_item> _item = new Vector<Lista_de_Hashtags_Inicio_Usuario_Registrado_item>();
	
	public Lista_de_Hashtags_Inicio_Usuario_Registrado(Lista_HG_US listaHGUS) {
		this._listaHGUS = listaHGUS;
		
		basededatos.Hashtag[] hashtags = Usuario.iUsuarioNoRegistrado.cargarHashtags();
		for (int i = 0; i < hashtags.length; i++) {
			Lista_de_Hashtags_Inicio_Usuario_Registrado_item item = new Lista_de_Hashtags_Inicio_Usuario_Registrado_item(this, hashtags[i]);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
	}
	
}