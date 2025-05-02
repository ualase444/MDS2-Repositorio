package interfaz;

import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_Usuario_Usuario_Registrado_normal extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Dropdown _desplegableBloqueo;
//	private Button _seguirUsuario;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;

	public Ver_perfil_de_Usuario_Usuario_Registrado_normal(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, Usuario_Autentificado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
	}
	
	public void Bloquear() {
		throw new UnsupportedOperationException();
	}

	public void Seguirusuario() {
		throw new UnsupportedOperationException();
	}
}