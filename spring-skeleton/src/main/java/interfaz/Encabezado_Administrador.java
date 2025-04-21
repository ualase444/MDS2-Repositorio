package interfaz;

import twitter.MainView;
import twitter.MainView.Pantalla;

public class Encabezado_Administrador extends Encabezado_Admin_Registrado_comun {
//	private Button _inicio;
	public Administrador _administrador;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;
	
	public Encabezado_Administrador(Administrador administrador) {
		super();
		this._administrador = administrador;
		inicializar();
	}
	
	public Encabezado_Administrador(Encabezado_Admin_Registrado encabezadoAdminRegistrado) {
		super();
		this._encabezadoAdminRegistrado = encabezadoAdminRegistrado;
		inicializar();
	}
	
	private void inicializar() {
		eliminarElementosUserRegistrado();
		this.getInicioAdmin_BT().addClickListener(event -> {
			this._administrador = new Administrador((MainView) Pantalla.MainView);
			Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(this._administrador);
		});
	}
	
	private void eliminarElementosUserRegistrado() {
		this.getInicioUR_BT().setVisible(false);
		this.getVerMiPerfil_BT().setVisible(false);
	}
	
}