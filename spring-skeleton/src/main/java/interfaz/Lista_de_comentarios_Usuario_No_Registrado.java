package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class Lista_de_comentarios_Usuario_No_Registrado extends Lista_de_comentarios_comun {
	public Lista_de_comentarios _listadecomentarios;
	public Vector<Lista_de_comentarios_Usuario_No_Registrado_item> _item = new Vector<Lista_de_comentarios_Usuario_No_Registrado_item>();
	public Iniciar_Sesion _iniciarSesion;
	
	public Lista_de_comentarios_Usuario_No_Registrado(Lista_de_comentarios listadecomentario) {
		this._listadecomentarios = listadecomentario;
		
		Lista_de_comentarios_Usuario_No_Registrado_item l1 = new Lista_de_comentarios_Usuario_No_Registrado_item(this, null);
		Lista_de_comentarios_Usuario_No_Registrado_item l2 = new Lista_de_comentarios_Usuario_No_Registrado_item(this, null);
		Lista_de_comentarios_Usuario_No_Registrado_item l3 = new Lista_de_comentarios_Usuario_No_Registrado_item(this, null);
		Lista_de_comentarios_Usuario_No_Registrado_item l4 = new Lista_de_comentarios_Usuario_No_Registrado_item(this, null);
		
		this.getContenido().as(VerticalLayout.class).add(l1);
		this.getContenido().as(VerticalLayout.class).add(l2);
		this.getContenido().as(VerticalLayout.class).add(l3);
		this.getContenido().as(VerticalLayout.class).add(l4);
	}
	
}