package interfaz;

import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario_NR_RE_Admin {
	public Ver_perfil_de_Usuario _verperfildeUsuario;
	public Ver_perfil_de_Usuario_Administrador _verperfildeUsuarioAdministrador;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;
	public Ver_mi_perfil _vermiperfil;

	public basededatos.Usuario_Registrado u;
	public Ver_perfil_de_Usuario_NR_RE_Admin(Ver_perfil_de_Usuario verperfildeUsuario, basededatos.Usuario_Registrado u) {
		this._verperfildeUsuario = verperfildeUsuario;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario_NR_RE_Admin_comun redirigirVerPerfilUsuario() {
		if(Usuario.tipoUsuario == TipoUsuario.ADMIN) {
			return VerperfildeUsuarioAdministrador();
		} else if (Usuario.tipoUsuario == TipoUsuario.REGISTRADO && Usuario.user.getId_usuario() == this.u.getId_usuario()) {
			return Vermiperfil();
		} else
			return VerperfildeUsuarioNRRE();
	}
	
	public Ver_perfil_de_Usuario_Administrador VerperfildeUsuarioAdministrador() {
		this._verperfildeUsuarioAdministrador = new Ver_perfil_de_Usuario_Administrador(this, this.u);
		return this._verperfildeUsuarioAdministrador;
	}

	public Ver_perfil_de_Usuario_NR_RE_comun VerperfildeUsuarioNRRE() {
		this._verperfildeUsuarioNRRE = new Ver_perfil_de_Usuario_NR_RE(this, this.u);
		return this._verperfildeUsuarioNRRE.redirigirVerPerfilUsuario();
	}

	public Ver_mi_perfil Vermiperfil() {
		this._vermiperfil = new Ver_mi_perfil(this, Usuario.user);
		return this._vermiperfil;
	}
}