package interfaz;

import java.util.Vector;

import vistas.VistaListadodeusuarios;

public class Listado_de_Usuarios extends VistaListadodeusuarios{
	public Usuario_No_Registrado _usuarioNoRegistrado;
	public Ver_perfil_de_Usuario_que_me_ha_Bloqueado _verperfildeUsuarioquemehaBloqueado;
	public Ver_perfil_de_Usuario_NR_RE_comun _verperfildeUsuarioNRREcomun;
	public Lista_HG_US _listaHGUS;
	public Vector<Listado_de_Usuarios_item> _item = new Vector<Listado_de_Usuarios_item>();
	
	public Listado_de_Usuarios(Usuario_No_Registrado usuarioNoRegistrado) {
		this._usuarioNoRegistrado = usuarioNoRegistrado;
	}
	
	public Listado_de_Usuarios(Ver_perfil_de_Usuario_que_me_ha_Bloqueado verperfildeUsuarioquemehaBloqueado) {
		this._verperfildeUsuarioquemehaBloqueado = verperfildeUsuarioquemehaBloqueado;
	}
	
	public Listado_de_Usuarios(Ver_perfil_de_Usuario_NR_RE_comun verperfildeUsuarioNRREcomun) {
		this._verperfildeUsuarioNRREcomun = verperfildeUsuarioNRREcomun;
	}
	
	public Listado_de_Usuarios(Lista_HG_US listaHGUS) {
		this._listaHGUS = listaHGUS;
	}
	
}