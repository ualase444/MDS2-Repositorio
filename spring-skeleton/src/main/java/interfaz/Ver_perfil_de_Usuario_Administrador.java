package interfaz;

public class Ver_perfil_de_Usuario_Administrador extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Button _banearUsuario;
//	private Button _eliminarUsuario;
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;

	public Ver_perfil_de_Usuario_Administrador(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin) {
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
	}
	
	public void Banearusuario() {
		throw new UnsupportedOperationException();
	}

	public void Eliminarusuario() {
		throw new UnsupportedOperationException();
	}
}