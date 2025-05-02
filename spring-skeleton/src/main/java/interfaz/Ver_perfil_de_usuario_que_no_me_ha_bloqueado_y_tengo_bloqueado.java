package interfaz;

import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Button _desbloquear;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;

	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, Usuario_Autentificado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
	}
	
	public void Desbloquear() {
		throw new UnsupportedOperationException();
	}
}