package interfaz;

import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_Usuario_NR_RE_comun extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Label _listadoDeUsuarios;
	public Listado_de_Usuarios _listadodeUsuarios;

	public Ver_perfil_de_Usuario_NR_RE_comun(Usuario_Autentificado u) {
		super(u);
	}
	
	public void ListadodeUsuarios() {
		throw new UnsupportedOperationException();
	}
}