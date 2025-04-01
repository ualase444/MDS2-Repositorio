package interfaz;

import java.util.Vector;

import vistas.VistaListademenciones;

public class Lista_de_menciones extends VistaListademenciones{
	public Lista_de_notificaciones _listadenotificaciones;
	public Vector<Lista_de_menciones_item> _item = new Vector<Lista_de_menciones_item>();
	
	public Lista_de_menciones(Lista_de_notificaciones listadenotificaciones) {
		this._listadenotificaciones = listadenotificaciones;
	}
}