package interfaz;

import java.util.Vector;

import vistas.VistaListadeseguimiento;

public class Lista_de_seguimiento extends VistaListadeseguimiento{
	public Lista_de_notificaciones _listadenotificaciones;
	public Vector<Lista_de_seguimiento_item> _item = new Vector<Lista_de_seguimiento_item>();
	
	public Lista_de_seguimiento(Lista_de_notificaciones listadenotificaciones) {
		this._listadenotificaciones = listadenotificaciones;
	}
}