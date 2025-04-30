package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaListadehashtagsiniciousuarioregistrado;

public class Lista_de_Hashtags_Inicio_Usuario_Registrado extends VistaListadehashtagsiniciousuarioregistrado{
	public Lista_HG_US _listaHGUS;
	public Vector<Lista_de_Hashtags_Inicio_Usuario_Registrado_item> _item = new Vector<Lista_de_Hashtags_Inicio_Usuario_Registrado_item>();
	
	public Lista_de_Hashtags_Inicio_Usuario_Registrado(Lista_HG_US listaHGUS) {
		this._listaHGUS = listaHGUS;
		
		Lista_de_Hashtags_Inicio_Usuario_Registrado_item l1 = new Lista_de_Hashtags_Inicio_Usuario_Registrado_item(this, null);
		Lista_de_Hashtags_Inicio_Usuario_Registrado_item l2 = new Lista_de_Hashtags_Inicio_Usuario_Registrado_item(this, null);
		this.getContenido().as(VerticalLayout.class).add(l1);
		this.getContenido().as(VerticalLayout.class).add(l2);
	}
	
}