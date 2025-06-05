package interfaz;

import vistas.VistaListadodeusuarios_item;

public class Listado_de_Usuarios_item extends VistaListadodeusuarios_item{
//	private Image _fotoDePerfil;
//	private Button _nick;
	public Listado_de_Usuarios _listadodeUsuarios;
	public Ver_perfil_de_Usuario _verperfildeUsuario;

	public diagrama_bd.Usuario_Registrado u;
	public Listado_de_Usuarios_item(Listado_de_Usuarios listadodeUsuarios, diagrama_bd.Usuario_Registrado u) {
		this._listadodeUsuarios = listadodeUsuarios;
		this.u = u;
	}
	
	public void VerperfildeUsuario() {
		throw new UnsupportedOperationException();
	}
}