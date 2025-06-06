package interfaz;

import vistas.VistaListademenciones_item;

public class Lista_de_menciones_item extends VistaListademenciones_item{
//	private Label _notificacionMencion;
	public Lista_de_menciones _listademenciones;
	
	basededatos.Usuario_Registrado u;
	public Lista_de_menciones_item(Lista_de_menciones listademenciones, basededatos.Usuario_Registrado u) {
		this._listademenciones = listademenciones;
		this.u = u;
		
		this.getMencionLB().setText("@" + this.u.getNickname() + " te ha mencionado en un tweet");
	}
}