package interfaz;

public class Encabezado_Usuario_No_Registrado extends Encabezado_comun {
//	private Button _iniciarSesion;
//	private Button _registrarse;
	public Usuario_No_Registrado _usuarioNoRegistrado;
	public Encabezado _encabezado;
	public Registrarse _registrarse;
	public API_Google _aPIGoogle;
	public Iniciar_Sesion _iniciarSesion;
	
	public Encabezado_Usuario_No_Registrado(Usuario_No_Registrado usuarioNoRegistrado) {
		this._usuarioNoRegistrado = usuarioNoRegistrado;
		eliminarElementosRegistradoAdmin();
	}
	
	public Encabezado_Usuario_No_Registrado(Encabezado encabezado) {
		this._encabezado = encabezado;
		eliminarElementosRegistradoAdmin();
	}
	
	public Encabezado_Usuario_No_Registrado(API_Google aPIGoogle) {
		this._aPIGoogle = aPIGoogle;
		eliminarElementosRegistradoAdmin();
	}
	
	private void eliminarElementosRegistradoAdmin() {
		this.getInicioAdmin_BT().setVisible(false);
		this.getInicioUR_BT().setVisible(false);
		this.getVerMiPerfil_BT().setVisible(false);
		this.getCerrarSesionBT().setVisible(false);
	}
	
	public void Registrarse() {
		throw new UnsupportedOperationException();
	}

	public void IniciarSesion() {
		throw new UnsupportedOperationException();
	}
}