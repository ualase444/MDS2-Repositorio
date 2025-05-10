package interfaz;

import diagrama_bd.Usuario_Registrado;
import twitter.MainView.Pantalla;

public class Ver_perfil_de_Usuario_Usuario_No_Registrado extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Button _seguirUsuarioB;
//	private Dropdown _desplegable;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;

	public Ver_perfil_de_Usuario_Usuario_No_Registrado(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
		
		this.getSeguirUsuario_BT().setVisible(false);
		this.getBloquearUsuario_BT().setVisible(false);
		
		this.getSeguirUsuario_NR_BT().addClickListener(event -> IniciarSesion());
		this.getBloquearUsuario_NR_BT().addClickListener(event -> IniciarSesion());
	}
	
	public void IniciarSesion() {
		this._iniciarSesion = new Iniciar_Sesion(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._iniciarSesion);
	}
}