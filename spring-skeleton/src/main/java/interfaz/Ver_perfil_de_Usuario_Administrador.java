package interfaz;

import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_Usuario_Administrador extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Button _banearUsuario;
//	private Button _eliminarUsuario;
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;

	public Ver_perfil_de_Usuario_Administrador(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, Usuario_Autentificado u) {
		super(u);
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		
		this.getContenidoListados_LAYOUT().setVisible(false);
		this.getSeguirUsuario_BT().setVisible(false);
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		this.getModificarPerfil_BT().setVisible(false);
		this.getEliminarPerfil_BT().setVisible(false);
		
		this.getBanearUsuario_BT().addClickListener(event -> Banearusuario());
		this.getEliminarUsuario_BT().addClickListener(event -> Eliminarusuario());
	}
	
	public void Banearusuario() {
		throw new UnsupportedOperationException();
	}

	public void Eliminarusuario() {
		throw new UnsupportedOperationException();
	}
}