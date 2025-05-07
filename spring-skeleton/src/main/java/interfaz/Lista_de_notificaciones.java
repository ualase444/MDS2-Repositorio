package interfaz;

public class Lista_de_notificaciones {
	public Ver_mi_perfil _vermiperfil;
	public Lista_de_menciones _listademenciones;
	public Lista_de_retweets _listaderetweets;
	public Lista_de_seguimiento _listadeseguimiento;

	public Lista_de_notificaciones(Ver_mi_perfil vermiperfil) {
		this._vermiperfil = vermiperfil;
	}
	
	public void redirigirLista(int numLista) {
		
	}
	
	public void Listademenciones() {
		throw new UnsupportedOperationException();
	}

	public void Listaderetweets() {
		throw new UnsupportedOperationException();
	}

	public void Listadeseguimiento() {
		throw new UnsupportedOperationException();
	}
}