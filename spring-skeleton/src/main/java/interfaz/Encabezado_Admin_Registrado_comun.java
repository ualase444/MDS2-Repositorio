package interfaz;

public class Encabezado_Admin_Registrado_comun extends Encabezado_comun {
//	private Button _cerrarSesion;

	public Encabezado_Admin_Registrado_comun() {
		this.getInicioUNoR_BT().setVisible(false);
		this.getIniciarSesionBT().setVisible(false);
		this.getRegistrarseBT().setVisible(false);
	}
	
	public void CerrarSesion() {
		throw new UnsupportedOperationException();
	}
}