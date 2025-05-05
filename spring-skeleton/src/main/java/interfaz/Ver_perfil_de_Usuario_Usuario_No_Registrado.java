package interfaz;

import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_Usuario_Usuario_No_Registrado extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Button _seguirUsuarioB;
//	private Dropdown _desplegable;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;

	public Ver_perfil_de_Usuario_Usuario_No_Registrado(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, Usuario_Autentificado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
	}
	
	public void IniciarSesion() {
		throw new UnsupportedOperationException();
	}
}