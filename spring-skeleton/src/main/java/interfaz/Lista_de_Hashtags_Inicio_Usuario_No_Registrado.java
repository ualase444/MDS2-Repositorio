package interfaz;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView.Usuario;
import vistas.VistaListadehashtagsiniciousuarionoregistrado;

public class Lista_de_Hashtags_Inicio_Usuario_No_Registrado extends VistaListadehashtagsiniciousuarionoregistrado{
	public Usuario_No_Registrado _usuarioNoRegistrado;
	public Vector<Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item> _item = new Vector<Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item>();

	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado(Usuario_No_Registrado usuarioNoRegistrado) {
		this._usuarioNoRegistrado = usuarioNoRegistrado;
		
		basededatos.Hashtag[] hashtags = Usuario.iUsuarioNoRegistrado.cargarHashtags();
		Arrays.sort(hashtags, Comparator.comparing(basededatos.Hashtag::getHashtag));
		for (int i = 0; i < hashtags.length; i++) {
			Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item item = new Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item(this, hashtags[i]);
			this.getContenido().as(VerticalLayout.class).add(item);
		}
	}
	
}