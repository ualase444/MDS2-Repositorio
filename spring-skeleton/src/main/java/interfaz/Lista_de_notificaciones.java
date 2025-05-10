package interfaz;

import com.vaadin.flow.component.Component;

public class Lista_de_notificaciones {
	public Ver_mi_perfil _vermiperfil;
	public Lista_de_menciones _listademenciones;
	public Lista_de_retweets _listaderetweets;
	public Lista_de_seguimiento _listadeseguimiento;

	public Lista_de_notificaciones(Ver_mi_perfil vermiperfil) {
		this._vermiperfil = vermiperfil;
	}
	
	public Component redirigirLista(int numLista) {
		if(numLista == 0) {
			return Listademenciones();
		} else if (numLista == 1) {
			return Listadeseguimiento();
		} else 
			return Listaderetweets();	
	}
	
	public Lista_de_menciones Listademenciones() {
		this._listademenciones = new Lista_de_menciones(this);
		return this._listademenciones;
	}

	public Lista_de_retweets Listaderetweets() {
		this._listaderetweets = new Lista_de_retweets(this);
		return this._listaderetweets;
	}

	public Lista_de_seguimiento Listadeseguimiento() {
		this._listadeseguimiento = new Lista_de_seguimiento(this);
		return this._listadeseguimiento;
	}
}