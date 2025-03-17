package interfaz;

import java.util.Vector;

public class Lista_de_comentarios_Usuario_Registrado extends Lista_de_comentarios_comun {
	public Lista_de_comentarios _listadecomentarios;
	public Vector<Lista_de_comentarios_Usuario_Registrado_item> _item = new Vector<Lista_de_comentarios_Usuario_Registrado_item>();
	
	public Lista_de_comentarios_Usuario_Registrado(Lista_de_comentarios listadecomentarios) {
		this._listadecomentarios = listadecomentarios;
	}
	
}