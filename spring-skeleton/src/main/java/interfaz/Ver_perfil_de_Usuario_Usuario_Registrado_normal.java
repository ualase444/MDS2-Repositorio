package interfaz;

import diagrama_bd.Usuario_Registrado;

public class Ver_perfil_de_Usuario_Usuario_Registrado_normal extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Dropdown _desplegableBloqueo;
//	private Button _seguirUsuario;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;

	public Ver_perfil_de_Usuario_Usuario_Registrado_normal(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		
		this.getSeguirUsuario_BT().addClickListener(event -> Seguirusuario());
		this.getBloquearUsuario_BT().addClickListener(event -> Bloquear());
	}
	
	public void Bloquear() {
		throw new UnsupportedOperationException();
	}

	public void Seguirusuario() {
		throw new UnsupportedOperationException();
	}
}