package interfaz;

import vistas.VistaListadeseguimiento_item;

public class Lista_de_seguimiento_item extends VistaListadeseguimiento_item{
//	private Label _notificacionSeguimiento;
	public Lista_de_seguimiento _listadeseguimiento;
	
	public basededatos.Usuario_Registrado u;
	public Lista_de_seguimiento_item(Lista_de_seguimiento listadeseguimiento, basededatos.Usuario_Registrado u) {
		this._listadeseguimiento = listadeseguimiento;
		this.u = u;
		
		this.getNotificacionSeguimientoLB().setText("@" + this.u.getNickname() + " ha empezado a seguirte");
	}
}