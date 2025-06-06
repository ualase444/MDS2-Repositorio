package interfaz;

import java.util.Vector;

import vistas.VistaListadecomentarioscomun;

public class Lista_de_comentarios_comun extends VistaListadecomentarioscomun{
//	private Label _seccionComentarios;
	public Vector<Lista_de_comentarios_comun_item> _item = new Vector<Lista_de_comentarios_comun_item>();
	
	basededatos.Tweet t;
	public Lista_de_comentarios_comun(basededatos.Tweet t) {
		this.t = t;
	}
}