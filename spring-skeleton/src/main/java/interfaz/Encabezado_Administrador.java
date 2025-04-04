package interfaz;

public class Encabezado_Administrador extends Encabezado_Admin_Registrado_comun {
//	private Button _inicio;
	public Administrador _administrador;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;
	
	public Encabezado_Administrador(Administrador administrador) {
		super();
		this._administrador = administrador;
		eliminarElementosUserRegistrado();
	}
	
	public Encabezado_Administrador(Encabezado_Admin_Registrado encabezadoAdminRegistrado) {
		super();
		this._encabezadoAdminRegistrado = encabezadoAdminRegistrado;
		eliminarElementosUserRegistrado();
	}
	
	private void eliminarElementosUserRegistrado() {
		this.getInicioUR_BT().setVisible(false);
		this.getVerMiPerfil_BT().setVisible(false);
	}
	
}